
// max number of threads = number of cores
// nếu nhi hon number of threads > number of cores thì sẽ có hiện tượng context switching (chuyển đổi giữa các thread) làm giảm hiệu năng
public class ThreadCounting {
    public static void main(String[] args) {

        System.out.println("Number of cpu cores: " + Runtime.getRuntime().availableProcessors());

        // N_{threads} = N_{CPU} + U_{CPU} \times (1 + \frac{W}{C})
        // Công thức này xuất phát từ Brian Goetz – Java Concurrency in Practice, dùng để cân bằng giữa CPU utilization và blocking time.
        // N_CPU: Số core CPU khả dụng cho application
        // U_CPU: Target CPU utilization
        // Tỷ lệ CPU bạn muốn sử dụng.
        // W: Wait time
        // Thời gian thread bị block vì:
        // C: Compute time
        // Thời gian CPU thực sự xử lý task.
        for (int i = 0; i < 1; i++) {
            new Thread(() -> {
                while (true) {
                    long start = System.currentTimeMillis();
                    for (int j = 0; j < 1000000000; j++) {

                    }
                    System.out.println("Thread " + Thread.currentThread().getName() + " finished in " + (System.currentTimeMillis() - start) + " ms");

                    try {
                        Thread.sleep(50); // W
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }).start();
        }

    }
}
