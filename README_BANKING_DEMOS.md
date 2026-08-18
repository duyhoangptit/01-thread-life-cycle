# Banking Thread Lifecycle Demos

Tổng hợp các ví dụ thực tế về Thread Lifecycle trong lĩnh vực ngân hàng (Banking).

## 📚 Danh sách các Demo

### 1. **BankTransactionDemo.java**
**Mô tả:** Xử lý giao dịch ngân hàng cơ bản

**Thread States được minh họa:**
- ✓ NEW - Thread vừa được khởi tạo
- ✓ RUNNABLE - Thread đang chạy
- ✓ TIMED_WAITING - Thread sleep trong quá trình xử lý
- ✓ TERMINATED - Thread hoàn thành

**Tình huống:** Một giao dịch ngân hàng đi qua các bước: xác thực → kiểm tra số dư → thực hiện chuyển khoản

---

### 2. **ATMConcurrencyDemo.java**
**Mô tả:** Nhiều khách hàng cùng sử dụng ATM

**Thread States được minh họa:**
- ✓ BLOCKED - Khách hàng chờ đợi ở cửa ATM khi có người khác đang dùng
- ✓ TIMED_WAITING - Khách hàng đang thực hiện giao dịch (sleep)

**Tình huống:** 
- Customer 1: Rút tiền (mất nhiều thời gian)
- Customer 2: Chuyển khoản (chờ ở BLOCKED state)
- Customer 3: Kiểm tra số dư (cũng bị BLOCKED)

**Khái niệm:** Synchronized block, lock contention

---

### 3. **LoanApprovalDemo.java**
**Mô tả:** Hệ thống phê duyệt khoản vay

**Thread States được minh họa:**
- ✓ WAITING - Loan Officer chờ Manager phê duyệt (sử dụng wait())
- ✓ TIMED_WAITING - Manager đang phân tích hồ sơ
- ✓ Notification - Sử dụng notify() để thông báo kết quả

**Tình huống:**
1. Loan Officer nộp hồ sơ → WAITING
2. Manager xem xét hồ sơ → TIMED_WAITING
3. Manager notify() → Loan Officer thức dậy và nhận kết quả

**Khái niệm:** wait(), notify(), inter-thread communication

---

### 4. **BankBatchProcessingDemo.java**
**Mô tả:** Xử lý hàng loạt giao dịch cuối ngày

**Thread States được minh họa:**
- ✓ NEW - Tất cả workers trước khi start
- ✓ RUNNABLE/TIMED_WAITING - Workers đang xử lý song song
- ✓ TERMINATED - Tất cả workers sau khi hoàn thành

**Các Worker Threads:**
1. Interest Calculator - Tính lãi suất
2. Recurring Transfer - Xử lý chuyển khoản định kỳ
3. Report Generator - Tạo báo cáo
4. Data Backup - Sao lưu dữ liệu

**Khái niệm:** Parallel processing, multiple worker threads

---

### 5. **AccountBalanceDemo.java**
**Mô tả:** Các thao tác trên số dư tài khoản

**Thread States được minh họa:**
- ✓ BLOCKED - Threads chờ lock để truy cập accountBalance
- ✓ TIMED_WAITING - Thread đang giữ lock và sleep

**Các Thread:**
1. Withdrawal Thread - Rút tiền
2. Deposit Thread - Nạp tiền  
3. Balance Check Thread - Kiểm tra số dư

**Khái niệm:** Race condition, synchronized access to shared resource

---

## 🚀 Cách chạy

### Chạy từng demo riêng lẻ:
```bash
cd src
javac BankTransactionDemo.java && java BankTransactionDemo
javac ATMConcurrencyDemo.java && java ATMConcurrencyDemo
javac LoanApprovalDemo.java && java LoanApprovalDemo
javac BankBatchProcessingDemo.java && java BankBatchProcessingDemo
javac AccountBalanceDemo.java && java AccountBalanceDemo
```

### Chạy tất cả demo cùng lúc:
```bash
cd src
javac *.java
java BankingThreadLifecycleMain
```

---

## 📊 Thread States Summary

| State | Mô tả | Ví dụ trong Banking |
|-------|-------|---------------------|
| **NEW** | Thread vừa tạo, chưa start() | Worker thread vừa được tạo nhưng chưa bắt đầu xử lý |
| **RUNNABLE** | Thread đang chạy hoặc sẵn sàng | Transaction đang được xử lý |
| **BLOCKED** | Chờ lock của synchronized | Khách hàng chờ ATM được giải phóng |
| **WAITING** | Chờ vô thời hạn (wait/join) | Loan Officer chờ Manager phê duyệt |
| **TIMED_WAITING** | Chờ có thời hạn (sleep) | Xử lý giao dịch mất 2 giây |
| **TERMINATED** | Thread đã hoàn thành | Giao dịch đã xử lý xong |

---

## 🎯 Điểm chính cần nhớ

1. **Synchronization** - Đảm bảo thread-safety khi truy cập shared resources
2. **wait() vs sleep()** - wait() giải phóng lock, sleep() không
3. **BLOCKED vs WAITING** - BLOCKED chờ lock, WAITING chờ notification
4. **Race Condition** - Nhiều threads cùng truy cập dữ liệu có thể gây lỗi
5. **Thread Communication** - Sử dụng wait(), notify(), notifyAll()

---

## 📝 Ghi chú

- Tất cả các demo đều sử dụng `Thread.sleep()` để mô phỏng các tác vụ tốn thời gian
- Trong production, nên sử dụng concurrent utilities như ExecutorService, CountDownLatch, etc.
- Các ví dụ này mang tính minh họa, thực tế sẽ phức tạp hơn

---

## 🔗 File gốc tham khảo
- `ThreadLifecycleDemo.java` - Demo ban đầu với ví dụ kho hàng

**Author:** Thread Lifecycle Learning Project  
**Purpose:** Educational - Học về Thread States trong Java

