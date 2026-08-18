/**
 * Demo Thread Lifecycle với ví dụ Account Balance Check
 * Minh họa: Race condition và synchronized blocks
 * States: BLOCKED khi nhiều threads cố truy cập tài nguyên chung
 */
public class AccountBalanceDemo {

    // Shared account balance
    private static double accountBalance = 1000.0;
    private static final Object balanceLock = new Object();

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== DEMO: Account Balance Operations ===");
        System.out.println("Số dư ban đầu: $" + accountBalance + "\n");

        // Thread 1: Rút tiền
        Thread withdrawal = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                synchronized (balanceLock) {
                    try {
                        System.out.println("[Withdrawal] Giao dịch #" + i + " - Đang xử lý...");
                        Thread.sleep(1000); // TIMED_WAITING while holding lock

                        double amount = 50.0;
                        if (accountBalance >= amount) {
                            accountBalance -= amount;
                            System.out.println("[Withdrawal] Rút $" + amount + " - Số dư còn: $" + accountBalance);
                        } else {
                            System.out.println("[Withdrawal] Số dư không đủ!");
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                // Small pause between transactions
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "WithdrawalThread");

        // Thread 2: Nạp tiền
        Thread deposit = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                synchronized (balanceLock) {
                    try {
                        System.out.println("[Deposit] Giao dịch #" + i + " - Đang xử lý...");
                        Thread.sleep(800);

                        double amount = 100.0;
                        accountBalance += amount;
                        System.out.println("[Deposit] Nạp $" + amount + " - Số dư hiện tại: $" + accountBalance);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "DepositThread");

        // Thread 3: Kiểm tra số dư
        Thread balanceCheck = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                synchronized (balanceLock) {
                    System.out.println("[Balance Check] Lần " + i + " - Số dư: $" + accountBalance);
                }

                try {
                    Thread.sleep(600);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "BalanceCheckThread");

        // Start all threads
        withdrawal.start();
        deposit.start();
        Thread.sleep(100); // Để 2 thread đầu chạy trước
        balanceCheck.start();

        // Check states while threads are competing for lock
        Thread.sleep(500);
        System.out.println("\n--- Trạng thái threads (đang cạnh tranh lock) ---");
        System.out.println("Withdrawal: " + withdrawal.getState());
        System.out.println("Deposit: " + deposit.getState()); // Có thể BLOCKED
        System.out.println("Balance Check: " + balanceCheck.getState()); // Có thể BLOCKED
        System.out.println("---\n");

        // Wait for completion
        withdrawal.join();
        deposit.join();
        balanceCheck.join();

        System.out.println("\n=== Tất cả giao dịch hoàn tất ===");
        System.out.println("Số dư cuối cùng: $" + accountBalance);

        // Verify states after completion
        System.out.println("\n--- Trạng thái sau khi hoàn thành ---");
        System.out.println("Withdrawal: " + withdrawal.getState());
        System.out.println("Deposit: " + deposit.getState());
        System.out.println("Balance Check: " + balanceCheck.getState());
        System.out.println("---");
    }
}

