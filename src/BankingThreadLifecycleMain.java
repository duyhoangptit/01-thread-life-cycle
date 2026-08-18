/**
 * Main Class để chạy tất cả các Banking Thread Lifecycle Demos
 * Tổng hợp 5 ví dụ thực tế về thread lifecycle trong ngành ngân hàng
 */
public class BankingThreadLifecycleMain {

    public static void main(String[] args) throws Exception {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║   BANKING THREAD LIFECYCLE DEMOS - TỔNG HỢP CÁC VÍ DỤ        ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        // Demo 1: Bank Transaction Processing
        System.out.println("\n【DEMO 1】 Bank Transaction Processing");
        System.out.println("Mô tả: Xử lý giao dịch ngân hàng - NEW, RUNNABLE, TIMED_WAITING, TERMINATED");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        BankTransactionDemo.main(args);
        pause();

        // Demo 2: ATM Concurrency
        System.out.println("\n【DEMO 2】 ATM Concurrency");
        System.out.println("Mô tả: Nhiều khách hàng sử dụng ATM - BLOCKED, TIMED_WAITING");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        ATMConcurrencyDemo.main(args);
        pause();

        // Demo 3: Loan Approval System
        System.out.println("\n【DEMO 3】 Loan Approval System");
        System.out.println("Mô tả: Hệ thống phê duyệt khoản vay - WAITING với wait() và notify()");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        LoanApprovalDemo.main(args);
        pause();

        // Demo 4: Bank Batch Processing
        System.out.println("\n【DEMO 4】 Banking End-of-Day Batch Processing");
        System.out.println("Mô tả: Xử lý hàng loạt cuối ngày với multiple worker threads");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        BankBatchProcessingDemo.main(args);
        pause();

        // Demo 5: Account Balance Operations
        System.out.println("\n【DEMO 5】 Account Balance Operations");
        System.out.println("Mô tả: Thao tác số dư tài khoản - Race condition và synchronization");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        AccountBalanceDemo.main(args);

        // Summary
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    TÓM TẮT CÁC TRẠNG THÁI                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println("✓ NEW            - Thread vừa được tạo, chưa start()");
        System.out.println("✓ RUNNABLE       - Thread đang chạy hoặc sẵn sàng chạy");
        System.out.println("✓ BLOCKED        - Thread chờ lock để vào synchronized block");
        System.out.println("✓ WAITING        - Thread chờ vô thời hạn (wait(), join())");
        System.out.println("✓ TIMED_WAITING  - Thread chờ có thời hạn (sleep(), wait(timeout))");
        System.out.println("✓ TERMINATED     - Thread đã hoàn thành");
        System.out.println("\n🎓 Tất cả các demo đã hoàn thành!");
    }

    private static void pause() throws InterruptedException {
        System.out.println("\n⏸  Pause 2 giây trước khi chuyển demo tiếp theo...\n");
        Thread.sleep(2000);
    }
}

