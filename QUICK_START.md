# Quick Start Guide - Banking Thread Lifecycle Demos

## 🚀 Cách chạy nhanh

### Option 1: Sử dụng script (Khuyến nghị)
```bash
./run-demos.sh
```
Script sẽ hiển thị menu để bạn chọn demo muốn chạy.

### Option 2: Chạy thủ công
```bash
cd src
javac *.java
java BankingThreadLifecycleMain  # Chạy tất cả demos
```

### Option 3: Chạy từng demo riêng lẻ
```bash
cd src
java BankTransactionDemo        # Demo 1: Giao dịch cơ bản
java ATMConcurrencyDemo          # Demo 2: ATM với nhiều khách hàng
java LoanApprovalDemo            # Demo 3: Phê duyệt khoản vay
java BankBatchProcessingDemo     # Demo 4: Xử lý hàng loạt
java AccountBalanceDemo          # Demo 5: Thao tác số dư
```

## 📚 Các file quan trọng

| File | Mô tả |
|------|-------|
| `README_BANKING_DEMOS.md` | Tài liệu chi tiết về tất cả demos |
| `run-demos.sh` | Script chạy demos với menu tương tác |
| `BankingThreadLifecycleMain.java` | Chạy tất cả 5 demos liên tiếp |
| `DemoComparison.java` | Bảng so sánh các demos |

## 🎯 Demos theo độ khó

1. ⭐ **BankTransactionDemo** - Bắt đầu từ đây nếu bạn mới học
2. ⭐⭐ **ATMConcurrencyDemo** - Học về BLOCKED state
3. ⭐⭐⭐ **LoanApprovalDemo** - Học về WAITING và notification
4. ⭐⭐⭐ **BankBatchProcessingDemo** - Học về parallel processing
5. ⭐⭐⭐⭐ **AccountBalanceDemo** - Học về race condition

## 💡 Thread States đã được minh họa

✅ **NEW** - Thread vừa tạo  
✅ **RUNNABLE** - Thread đang chạy  
✅ **BLOCKED** - Thread chờ lock  
✅ **WAITING** - Thread chờ vô thời hạn (wait, join)  
✅ **TIMED_WAITING** - Thread chờ có thời hạn (sleep)  
✅ **TERMINATED** - Thread đã hoàn thành  

## 🔍 Xem thêm

Đọc `README_BANKING_DEMOS.md` để biết thêm chi tiết về từng demo!

