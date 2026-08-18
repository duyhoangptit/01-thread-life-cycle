/**
 * Demo Thread Lifecycle với ví dụ Banking Batch Processing
 * Minh họa: Xử lý hàng loạt giao dịch cuối ngày
 * Sử dụng: NEW, RUNNABLE, TIMED_WAITING, TERMINATED
 * Pattern: Multiple worker threads
 */
public class BankBatchProcessingDemo {

    private static int processedCount = 0;
    private static final Object counterLock = new Object();

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== DEMO: Banking End-of-Day Batch Processing ===\n");

        // Tạo nhiều worker threads để xử lý các tác vụ khác nhau

        // Worker 1: Tính lãi suất tiền gửi
        Thread interestCalculator = new Thread(() -> {
            try {
                System.out.println("[Interest Calculator] Bắt đầu tính lãi suất...");
                for (int i = 1; i <= 5; i++) {
                    Thread.sleep(800);
                    System.out.println("[Interest Calculator] Xử lý tài khoản #" + i);
                    incrementCounter();
                }
                System.out.println("[Interest Calculator] Hoàn thành tính lãi!");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "InterestCalculator");

        // Worker 2: Xử lý chuyển khoản định kỳ
        Thread recurringTransfer = new Thread(() -> {
            try {
                System.out.println("[Recurring Transfer] Bắt đầu xử lý chuyển khoản định kỳ...");
                for (int i = 1; i <= 4; i++) {
                    Thread.sleep(1000);
                    System.out.println("[Recurring Transfer] Thực hiện chuyển khoản #" + i);
                    incrementCounter();
                }
                System.out.println("[Recurring Transfer] Hoàn thành!");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "RecurringTransfer");

        // Worker 3: Tạo báo cáo giao dịch
        Thread reportGenerator = new Thread(() -> {
            try {
                System.out.println("[Report Generator] Bắt đầu tạo báo cáo...");
                for (int i = 1; i <= 3; i++) {
                    Thread.sleep(1200);
                    System.out.println("[Report Generator] Tạo báo cáo phần " + i);
                    incrementCounter();
                }
                System.out.println("[Report Generator] Báo cáo hoàn thành!");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "ReportGenerator");

        // Worker 4: Backup dữ liệu
        Thread dataBackup = new Thread(() -> {
            try {
                System.out.println("[Data Backup] Bắt đầu backup dữ liệu...");
                Thread.sleep(2000);
                System.out.println("[Data Backup] Backup database...");
                Thread.sleep(1500);
                System.out.println("[Data Backup] Backup hoàn tất!");
                incrementCounter();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "DataBackup");

        // Kiểm tra trạng thái NEW
        System.out.println("\n--- Trạng thái trước khi start ---");
        System.out.println("Interest Calculator: " + interestCalculator.getState());
        System.out.println("Recurring Transfer: " + recurringTransfer.getState());
        System.out.println("Report Generator: " + reportGenerator.getState());
        System.out.println("Data Backup: " + dataBackup.getState());
        System.out.println("---\n");

        // Khởi động tất cả workers
        long startTime = System.currentTimeMillis();
        interestCalculator.start();
        recurringTransfer.start();
        reportGenerator.start();
        dataBackup.start();

        // Kiểm tra trạng thái trong quá trình chạy
        Thread.sleep(1000);
        System.out.println("\n--- Trạng thái trong quá trình xử lý ---");
        System.out.println("Interest Calculator: " + interestCalculator.getState());
        System.out.println("Recurring Transfer: " + recurringTransfer.getState());
        System.out.println("Report Generator: " + reportGenerator.getState());
        System.out.println("Data Backup: " + dataBackup.getState());
        System.out.println("Tổng tasks đã xử lý: " + processedCount);
        System.out.println("---\n");

        // Đợi tất cả workers hoàn thành
        interestCalculator.join();
        recurringTransfer.join();
        reportGenerator.join();
        dataBackup.join();

        long endTime = System.currentTimeMillis();

        // Kiểm tra trạng thái TERMINATED
        System.out.println("\n--- Trạng thái sau khi hoàn thành ---");
        System.out.println("Interest Calculator: " + interestCalculator.getState());
        System.out.println("Recurring Transfer: " + recurringTransfer.getState());
        System.out.println("Report Generator: " + reportGenerator.getState());
        System.out.println("Data Backup: " + dataBackup.getState());
        System.out.println("---");

        System.out.println("\n=== Batch Processing Hoàn Thành ===");
        System.out.println("Tổng tasks đã xử lý: " + processedCount);
        System.out.println("Thời gian xử lý: " + (endTime - startTime) + "ms");
    }

    private static void incrementCounter() {
        synchronized (counterLock) {
            processedCount++;
        }
    }
}

