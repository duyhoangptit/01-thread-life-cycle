/**
 * Demo Thread Lifecycle với ví dụ giao dịch ngân hàng
 * Minh họa: NEW, RUNNABLE, TIMED_WAITING, TERMINATED
 */
public class BankTransactionDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== DEMO: Bank Transaction Processing ===\n");

        // Tạo thread xử lý giao dịch
        Thread transactionProcessor = new Thread(() -> {
            try {
                System.out.println("[Transaction Processor] Bắt đầu xử lý giao dịch...");
                // Giả lập thời gian xử lý giao dịch
                Thread.sleep(2000);
                System.out.println("[Transaction Processor] Xác thực tài khoản...");
                Thread.sleep(1000);
                System.out.println("[Transaction Processor] Kiểm tra số dư...");
                Thread.sleep(1000);
                System.out.println("[Transaction Processor] Thực hiện chuyển khoản...");
                Thread.sleep(1500);
                System.out.println("[Transaction Processor] Giao dịch hoàn tất!");
            } catch (InterruptedException e) {
                System.out.println("[Transaction Processor] Giao dịch bị hủy!");
            }
        }, "TransactionProcessor");

        // NEW state
        System.out.println("1. Trạng thái sau khi tạo thread: " + transactionProcessor.getState());

        // Khởi động thread
        transactionProcessor.start();
        System.out.println("Status sau khi start: " + transactionProcessor.getState());

        // RUNNABLE state
        Thread.sleep(100);
        System.out.println("2. Trạng thái sau khi start: " + transactionProcessor.getState());

        // TIMED_WAITING state (trong khi thread đang sleep)
        Thread.sleep(500);
        System.out.println("3. Trạng thái khi đang xử lý (sleep): " + transactionProcessor.getState());

        // Đợi thread hoàn thành
        transactionProcessor.join();

        // TERMINATED state
        System.out.println("4. Trạng thái sau khi hoàn thành: " + transactionProcessor.getState());

        System.out.println("\n=== END DEMO ===");
    }
}

