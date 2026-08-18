    /**
 * Demo Thread Lifecycle với ví dụ hệ thống phê duyệt khoản vay
 * Minh họa: WAITING state với wait() và notify()
 * Mô phỏng luồng: Nhân viên nộp hồ sơ -> Chờ phê duyệt -> Manager phê duyệt
 */
public class LoanApprovalDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== DEMO: Loan Approval System ===\n");

        // Shared object cho việc đồng bộ hóa
        Object loanApplication = new Object();

        // Cờ đánh dấu trạng thái
        boolean[] isApproved = {false};

        // Thread 1: Nhân viên nộp hồ sơ và chờ phê duyệt
        Thread loanOfficer = new Thread(() -> {
            synchronized (loanApplication) {
                try {
                    System.out.println("[Loan Officer] Nhận hồ sơ vay từ khách hàng");
                    System.out.println("[Loan Officer] Kiểm tra hồ sơ ban đầu...");
                    Thread.sleep(1000);

                    System.out.println("[Loan Officer] Nộp hồ sơ lên Manager để phê duyệt");
                    System.out.println("[Loan Officer] Đang chờ kết quả phê duyệt...");

                    // WAITING state - chờ manager phê duyệt
                    loanApplication.wait();

                    System.out.println("[Loan Officer] Nhận được kết quả!");
                    if (isApproved[0]) {
                        System.out.println("[Loan Officer] Khoản vay được PHÊ DUYỆT! Thông báo khách hàng.");
                    } else {
                        System.out.println("[Loan Officer] Khoản vay BỊ TỪ CHỐI! Thông báo khách hàng.");
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "LoanOfficer");

        // Thread 2: Manager xem xét và phê duyệt
        Thread manager = new Thread(() -> {
            synchronized (loanApplication) {
                try {
                    System.out.println("[Manager] Chuẩn bị xem xét hồ sơ vay...");
                    Thread.sleep(1500);

                    System.out.println("[Manager] Đang phân tích hồ sơ tín dụng...");
                    Thread.sleep(2000); // TIMED_WAITING

                    System.out.println("[Manager] Kiểm tra thu nhập và tài sản thế chấp...");
                    Thread.sleep(1500);

                    System.out.println("[Manager] Đánh giá rủi ro...");
                    Thread.sleep(1000);

                    // Quyết định phê duyệt
                    isApproved[0] = true;
                    System.out.println("[Manager] Đã đưa ra quyết định! Thông báo cho Loan Officer.");

                    // Notify để đánh thức loan officer
                    loanApplication.notify();

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Manager");

        // Bắt đầu quy trình
        loanOfficer.start();
        Thread.sleep(500);

        // Kiểm tra trạng thái WAITING
        System.out.println("\n--- Kiểm tra trạng thái ---");
        System.out.println("Loan Officer (đang chờ phê duyệt): " + loanOfficer.getState()); // WAITING
        System.out.println("---\n");

        // Manager bắt đầu xem xét
        manager.start();
        Thread.sleep(1000);

        System.out.println("\n--- Kiểm tra trạng thái (trong quá trình) ---");
        System.out.println("Loan Officer: " + loanOfficer.getState()); // WAITING
        System.out.println("Manager (đang phân tích): " + manager.getState()); // TIMED_WAITING
        System.out.println("---\n");

        // Đợi cả hai hoàn thành
        manager.join();
        loanOfficer.join();

        System.out.println("\n=== Quy trình phê duyệt hoàn tất ===");
    }
}

