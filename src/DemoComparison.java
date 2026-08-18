/*
 * ════════════════════════════════════════════════════════════════════════
 *                  BẢNG SO SÁNH CÁC BANKING DEMOS
 * ════════════════════════════════════════════════════════════════════════
 *
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │  DEMO 1: BankTransactionDemo                                        │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │  Mức độ: ⭐ Cơ bản                                                  │
 * │  States: NEW → RUNNABLE → TIMED_WAITING → TERMINATED                │
 * │  Threads: 1 thread                                                  │
 * │  Khái niệm: Basic thread lifecycle                                  │
 * │  Use case: Xử lý 1 giao dịch đơn giản                              │
 * └─────────────────────────────────────────────────────────────────────┘
 *
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │  DEMO 2: ATMConcurrencyDemo                                         │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │  Mức độ: ⭐⭐ Trung bình                                            │
 * │  States: RUNNABLE → BLOCKED → TIMED_WAITING → TERMINATED            │
 * │  Threads: 3 threads (3 khách hàng)                                  │
 * │  Khái niệm: Synchronized block, BLOCKED state, lock contention      │
 * │  Use case: Nhiều người dùng cùng truy cập 1 tài nguyên             │
 * └─────────────────────────────────────────────────────────────────────┘
 *
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │  DEMO 3: LoanApprovalDemo                                           │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │  Mức độ: ⭐⭐⭐ Nâng cao                                             │
 * │  States: WAITING → TIMED_WAITING → RUNNABLE → TERMINATED            │
 * │  Threads: 2 threads (Officer & Manager)                             │
 * │  Khái niệm: wait(), notify(), inter-thread communication            │
 * │  Use case: Workflow với dependency giữa các threads                │
 * └─────────────────────────────────────────────────────────────────────┘
 *
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │  DEMO 4: BankBatchProcessingDemo                                    │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │  Mức độ: ⭐⭐⭐ Nâng cao                                             │
 * │  States: NEW → RUNNABLE → TIMED_WAITING → TERMINATED                │
 * │  Threads: 4 worker threads chạy song song                           │
 * │  Khái niệm: Parallel processing, multiple workers, shared counter   │
 * │  Use case: Batch processing, xử lý hàng loạt cuối ngày             │
 * └─────────────────────────────────────────────────────────────────────┘
 *
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │  DEMO 5: AccountBalanceDemo                                         │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │  Mức độ: ⭐⭐⭐⭐ Chuyên sâu                                         │
 * │  States: BLOCKED → TIMED_WAITING → RUNNABLE → TERMINATED            │
 * │  Threads: 3 threads (Withdrawal, Deposit, Check)                    │
 * │  Khái niệm: Race condition, thread-safe operations, shared state    │
 * │  Use case: Concurrent access to shared mutable data                │
 * └─────────────────────────────────────────────────────────────────────┘
 *
 * ════════════════════════════════════════════════════════════════════════
 *                     THREAD STATES CHEAT SHEET
 * ════════════════════════════════════════════════════════════════════════
 *
 * 1. NEW
 *    - Thread được tạo nhưng chưa gọi start()
 *    - Ví dụ: Thread t = new Thread(() -> {...});
 *
 * 2. RUNNABLE
 *    - Thread đang chạy hoặc sẵn sàng chạy
 *    - Ví dụ: Sau khi gọi t.start()
 *
 * 3. BLOCKED
 *    - Thread chờ để vào synchronized block/method
 *    - Ví dụ: synchronized(lock) { ... } khi lock đang bị giữ
 *
 * 4. WAITING
 *    - Thread chờ vô thời hạn
 *    - Ví dụ: wait(), join() (không có timeout)
 *
 * 5. TIMED_WAITING
 *    - Thread chờ với thời gian giới hạn
 *    - Ví dụ: sleep(1000), wait(1000), join(1000)
 *
 * 6. TERMINATED
 *    - Thread đã hoàn thành execution
 *    - Ví dụ: Sau khi run() method kết thúc
 *
 * ════════════════════════════════════════════════════════════════════════
 *                     BEST PRACTICES
 * ════════════════════════════════════════════════════════════════════════
 *
 * ✓ Luôn sử dụng synchronized khi truy cập shared mutable data
 * ✓ Prefer wait() over busy-waiting (while loops)
 * ✓ Always call wait() inside a synchronized block
 * ✓ Use notify()/notifyAll() để đánh thức waiting threads
 * ✓ Catch InterruptedException properly
 * ✓ Sử dụng join() để đợi threads hoàn thành
 * ✓ Trong production: Sử dụng ExecutorService thay vì raw threads
 *
 * ════════════════════════════════════════════════════════════════════════
 *                     LỘ TRÌNH HỌC TẬP
 * ════════════════════════════════════════════════════════════════════════
 *
 * Bước 1: Chạy BankTransactionDemo         (Hiểu basic lifecycle)
 * Bước 2: Chạy ATMConcurrencyDemo          (Hiểu BLOCKED state)
 * Bước 3: Chạy LoanApprovalDemo            (Hiểu WAITING & notification)
 * Bước 4: Chạy BankBatchProcessingDemo     (Hiểu parallel processing)
 * Bước 5: Chạy AccountBalanceDemo          (Hiểu race condition)
 * Bước 6: Chạy BankingThreadLifecycleMain  (Xem tất cả demos)
 *
 * ════════════════════════════════════════════════════════════════════════
 */

public class DemoComparison {
    // This is a documentation file - no executable code
    // Refer to individual demo files for runnable examples
}

