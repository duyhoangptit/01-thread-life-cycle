#!/bin/bash

# Script để chạy các Banking Thread Lifecycle Demos

echo "╔════════════════════════════════════════════════════════════════╗"
echo "║       BANKING THREAD LIFECYCLE DEMOS - RUN SCRIPT             ║"
echo "╚════════════════════════════════════════════════════════════════╝"
echo ""

cd "$(dirname "$0")/src"

# Compile all files
echo "🔨 Đang compile tất cả các file Java..."
javac *.java

if [ $? -ne 0 ]; then
    echo "❌ Compile thất bại!"
    exit 1
fi

echo "✅ Compile thành công!"
echo ""

# Menu
while true; do
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "Chọn demo để chạy:"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "1. Bank Transaction Demo          (Cơ bản ⭐)"
    echo "2. ATM Concurrency Demo           (Trung bình ⭐⭐)"
    echo "3. Loan Approval Demo             (Nâng cao ⭐⭐⭐)"
    echo "4. Bank Batch Processing Demo     (Nâng cao ⭐⭐⭐)"
    echo "5. Account Balance Demo           (Chuyên sâu ⭐⭐⭐⭐)"
    echo "6. Chạy TẤT CẢ các demos"
    echo "7. Thread Lifecycle Demo (Kho hàng - File gốc)"
    echo "0. Thoát"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    read -p "Nhập lựa chọn của bạn: " choice
    echo ""

    case $choice in
        1)
            echo "▶️  Chạy Bank Transaction Demo..."
            java BankTransactionDemo
            ;;
        2)
            echo "▶️  Chạy ATM Concurrency Demo..."
            java ATMConcurrencyDemo
            ;;
        3)
            echo "▶️  Chạy Loan Approval Demo..."
            java LoanApprovalDemo
            ;;
        4)
            echo "▶️  Chạy Bank Batch Processing Demo..."
            java BankBatchProcessingDemo
            ;;
        5)
            echo "▶️  Chạy Account Balance Demo..."
            java AccountBalanceDemo
            ;;
        6)
            echo "▶️  Chạy TẤT CẢ các demos..."
            java BankingThreadLifecycleMain
            ;;
        7)
            echo "▶️  Chạy Thread Lifecycle Demo (Kho hàng)..."
            java ThreadLifecycleDemo
            ;;
        0)
            echo "👋 Tạm biệt!"
            exit 0
            ;;
        *)
            echo "❌ Lựa chọn không hợp lệ!"
            ;;
    esac

    echo ""
    read -p "Nhấn Enter để tiếp tục..."
    echo ""
done

