import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * So sánh hiệu năng giữa validate TUẦN TỰ (sequential) và SONG SONG (parallel)
 * cho bộ rule thuần CPU-bound: required field, min/max length, format date, age check.
 *
 * Cách chạy:
 *   javac ValidationBenchmark.java
 *   java ValidationBenchmark
 *
 * Không cần thư viện ngoài (pure JDK).
 */
public class ValidationBenchmark {

    // ============ 1. MODEL ============

    record Member(int id, String fullName, String email, String phone, String dob) {
    }

    record ValidationResult(int memberId, boolean valid, List<String> errors) {
        static ValidationResult ok(int id) {
            return new ValidationResult(id, true, List.of());
        }

        static ValidationResult fail(int id, List<String> errors) {
            return new ValidationResult(id, false, errors);
        }
    }

    // ============ 2. RULE ENGINE (pure function, không giữ state) ============

    static final DateTimeFormatter DOB_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    static ValidationResult validate(Member m) {
        List<String> errors = new ArrayList<>(4);

        // required field
        if (isBlank(m.fullName())) errors.add("fullName is required");
        if (isBlank(m.email())) errors.add("email is required");
        if (isBlank(m.phone())) errors.add("phone is required");
        if (isBlank(m.dob())) errors.add("dob is required");

        // min/max length
        if (!isBlank(m.fullName()) && (m.fullName().length() < 2 || m.fullName().length() > 50)) {
            errors.add("fullName length must be between 2 and 50");
        }
        if (!isBlank(m.phone()) && (m.phone().length() < 9 || m.phone().length() > 11)) {
            errors.add("phone length must be between 9 and 11");
        }

        // date format + age check
        if (!isBlank(m.dob())) {
            try {
                LocalDate dob = LocalDate.parse(m.dob(), DOB_FORMAT);
                int age = Period.between(dob, LocalDate.now()).getYears();
                if (age < 18) errors.add("age must be >= 18");
                if (age > 120) errors.add("age is invalid (> 120)");
            } catch (DateTimeParseException e) {
                errors.add("dob format invalid, expected yyyy-MM-dd");
            }
        }

        return errors.isEmpty() ? ValidationResult.ok(m.id()) : ValidationResult.fail(m.id(), errors);
    }

    static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    // ============ 3. FLOW TUẦN TỰ ============

    static List<ValidationResult> validateSequential(List<Member> members) {
        List<ValidationResult> results = new ArrayList<>(members.size());
        for (Member m : members) {
            results.add(validate(m));
        }
        return results;
    }

    // ============ 4. FLOW SONG SONG (ExecutorService + Future, giữ đúng thứ tự) ============

    static List<ValidationResult> validateParallel(List<Member> members, ExecutorService executor) throws Exception {
        List<Future<ValidationResult>> futures = new ArrayList<>(members.size());
        for (Member m : members) {
            futures.add(executor.submit(() -> validate(m)));
        }
        List<ValidationResult> results = new ArrayList<>(members.size());
        for (Future<ValidationResult> f : futures) {
            results.add(f.get());
        }
        return results;
    }

    // ============ 5. FLOW SONG SONG (parallelStream, gọn hơn) ============

    static List<ValidationResult> validateParallelStream(List<Member> members) {
        return members.parallelStream()
                .map(ValidationBenchmark::validate)
                .toList();
    }

    // ============ 6. SINH DATA MẪU (có trộn cả invalid để rule chạy đủ nhánh) ============

    static List<Member> generateMembers(int n, long seed) {
        Random rnd = new Random(seed);
        List<Member> members = new ArrayList<>(n);
        String[] names = {"Nguyen Van A", "Tran Thi B", "", "X", "Le Van C Rat Dai Ten De Test Do Dai Toi Da Cho Phep Cua Field Nay"};
        for (int i = 0; i < n; i++) {
            String name = names[rnd.nextInt(names.length)];
            String email = rnd.nextInt(20) == 0 ? "" : "user" + i + "@bank.com";
            String phone = rnd.nextInt(15) == 0 ? "123" : "09" + (10000000 + rnd.nextInt(89999999));
            int year = 1930 + rnd.nextInt(100); // có cả case < 18 tuổi và quá 120 tuổi
            String dob = rnd.nextInt(25) == 0 ? "31-12-2000" /* sai format */
                    : String.format("%04d-%02d-%02d", year, 1 + rnd.nextInt(12), 1 + rnd.nextInt(28));
            members.add(new Member(i, name, email, phone, dob));
        }
        return members;
    }

    // ============ 7. BENCHMARK HARNESS ============

    static long timeMillis(RunnableThrows task) throws Exception {
        long start = System.nanoTime();
        task.run();
        return (System.nanoTime() - start) / 1_000_000;
    }

    interface RunnableThrows {
        void run() throws Exception;
    }

    public static void main(String[] args) throws Exception {
        int[] sizes = {1_000, 10_000, 100_000, 1_000_000};
        int poolSize = Runtime.getRuntime().availableProcessors();

        System.out.println("CPU cores available: " + poolSize);
        System.out.printf("%-10s | %-12s | %-18s | %-16s | %-10s | %-10s%n",
                "Rows", "Sequential", "Parallel(Executor)", "ParallelStream", "Speedup(Ex)", "Speedup(PS)");
        System.out.println("-".repeat(95));

        for (int n : sizes) {
            List<Member> members = generateMembers(n, 42);

            // warm-up (để JIT compile, tránh đo nhầm lúc code chưa "nóng")
            validateSequential(members);
            validateParallelStream(members);
            ExecutorService warmupExec = Executors.newFixedThreadPool(poolSize);
            validateParallel(members, warmupExec);
            warmupExec.shutdown();

            // đo thật, lấy trung bình 3 lần chạy
            long seqTotal = 0, exTotal = 0, psTotal = 0;
            int rounds = 3;
            for (int r = 0; r < rounds; r++) {
                seqTotal += timeMillis(() -> validateSequential(members));

                ExecutorService exec = Executors.newFixedThreadPool(poolSize);
                long[] exTime = new long[1];
                exTime[0] = timeMillis(() -> validateParallel(members, exec));
                exec.shutdown();
                exTotal += exTime[0];

                psTotal += timeMillis(() -> validateParallelStream(members));
            }
            long seqAvg = seqTotal / rounds;
            long exAvg = exTotal / rounds;
            long psAvg = psTotal / rounds;

            String speedupEx = seqAvg == 0 ? "-" : String.format("%.2fx", seqAvg / (double) Math.max(exAvg, 1));
            String speedupPs = seqAvg == 0 ? "-" : String.format("%.2fx", seqAvg / (double) Math.max(psAvg, 1));

            System.out.printf("%-10d | %-12s | %-18s | %-16s | %-10s | %-10s%n",
                    n, seqAvg + "ms", exAvg + "ms", psAvg + "ms", speedupEx, speedupPs);
        }

        System.out.println();
        System.out.println("Ghi chú: với N nhỏ (1,000 - 10,000), overhead tạo thread pool / submit task");
        System.out.println("thường LỚN HƠN thời gian xử lý thật => parallel có thể chậm hơn hoặc bằng sequential.");
        System.out.println("Chỉ khi N đủ lớn (thường >= 100,000 - 1,000,000 với rule nhẹ như thế này) thì");
        System.out.println("parallel mới thắng rõ rệt.");
    }
}
