import java.util.concurrent.locks.ReentrantLock;

/**
 * Demo Thread Lifecycle với ví dụ ATM
 * Minh họa: WAITING, BLOCKED, TIMED_WAITING
 * Mô phỏng nhiều khách hàng sử dụng ATM đồng thời
 */
public class ATMConcurrencyDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== DEMO: ATM Concurrency - Multiple Customers ===\n");

        // Object lock đại diện cho ATM machine (chỉ 1 người dùng tại 1 thời điểm)
//        Object atmLock = new Object();

        // Sử dụng fair lock - đảm bảo thứ tự FIFO
        ReentrantLock atmLock = new ReentrantLock(true);


        // Khách hàng 1: Rút tiền mất nhiều thời gian
        Thread customer1 = new Thread(() -> {
            System.out.println("[Customer 1] Đang chờ đến lượt...");
            synchronized (atmLock) {
                try {
                    System.out.println("[Customer 1] Bắt đầu sử dụng ATM");
                    System.out.println("[Customer 1] Nhập mã PIN...");
                    Thread.sleep(1500); // TIMED_WAITING
                    System.out.println("[Customer 1] Kiểm tra số dư...");
                    Thread.sleep(1000);
                    System.out.println("[Customer 1] Rút tiền...");
                    Thread.sleep(2000);
                    System.out.println("[Customer 1] Hoàn tất! Rời khỏi ATM");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Customer-1");

        // Khách hàng 2: Chuyển khoản
        Thread customer2 = new Thread(() -> {
            System.out.println("[Customer 2] Đang chờ đến lượt...");
            synchronized (atmLock) {
                try {
                    System.out.println("[Customer 2] Bắt đầu sử dụng ATM");
                    System.out.println("[Customer 2] Thực hiện chuyển khoản...");
                    Thread.sleep(2500); // TIMED_WAITING
                    System.out.println("[Customer 2] Hoàn tất! Rời khỏi ATM");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Customer-2");

        // Khách hàng 3: Chỉ kiểm tra số dư (nhanh)
        Thread customer3 = new Thread(() -> {
            System.out.println("[Customer 3] Đang chờ đến lượt...");
            synchronized (atmLock) {
                try {
                    System.out.println("[Customer 3] Bắt đầu sử dụng ATM");
                    System.out.println("[Customer 3] Kiểm tra số dư...");
                    Thread.sleep(800);
                    System.out.println("[Customer 3] Hoàn tất! Rời khỏi ATM");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Customer-3");

        // Bắt đầu mô phỏng
        customer1.start();
        Thread.sleep(200);
        customer2.start();
        Thread.sleep(200);
        customer3.start();

        // Kiểm tra trạng thái các thread
        Thread.sleep(500);
        System.out.println("\n--- Kiểm tra trạng thái ---");
        System.out.println("Customer 1 (đang dùng ATM - sleep): " + customer1.getState()); // TIMED_WAITING
        System.out.println("Customer 2 (chờ ở cửa ATM): " + customer2.getState()); // BLOCKED
        System.out.println("Customer 3 (chờ ở cửa ATM): " + customer3.getState()); // BLOCKED
        System.out.println("---\n");

        // Đợi tất cả hoàn thành
        customer1.join();
        customer2.join();
        customer3.join();

        System.out.println("\n=== Tất cả khách hàng đã hoàn tất ===");
    }
}

