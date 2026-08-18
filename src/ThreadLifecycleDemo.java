public class ThreadLifecycleDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Bắt đầu demo thread lifecycle - ví dụ kho hàng");

        // Phàn 1: Các trạng thái cơ bản (New - Runnable - Terminated)
        Thread t1  = new Thread(()  -> {
            // làm việc nhẹ nhàng
        }, "Staff-Beginner");

        System.out.println("1: Khi vừa khởi tạo (Staff-Beginner): " + t1.getState()); // New
        t1.start();
        System.out.println("2: Khi vừa khởi tạo (Staff-Beginner): " + t1.getState()); // Runnable
        t1.join();
        System.out.println("3: Khi vừa khởi tạo (Staff-Beginner): " + t1.getState()); // Terminated

        // 3:

        // Phần 2: Waiting vs timed waiting vs blocked
        Object warehouseKey = new Object();// Chia khoa kho hang

        // Nhan vien 1: Kiem tra kho hang - Se roi vao waiting
        Thread staffCheck = new Thread(() -> {
            synchronized (warehouseKey) {
                try {
                    System.out.println(" [Staff-check] Da vao kho. Het hang! Ngoi cho nhap hang");
                    warehouseKey.wait();
                    System.out.println("  [Staff-check] Nhan duoc thong bao. Di ra kho hang");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Staff-check");

        // Nhan vien 2: NHan hang - Se gay ra time-waiting & giu khoa lam blocked nguoi khac
        Thread staffImport = new Thread(() -> {
            synchronized (warehouseKey) {
                try {
                    System.out.println(" [Staff-import] Nhap hang vao kho hang");
                    Thread.sleep(3000);
                    System.out.println(" [Staff-import] Da nhap hang. Bao cho staff check biet");
                    warehouseKey.notify();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Staff-import");

        // Nhan vien 3: Can gap (se bi blocked)
        Thread staffUrgent = new Thread(() -> {
            System.out.println("Staff urgent dang chay toi cua kho");
            synchronized (warehouseKey) {
                System.out.printf("staff urgent cuoi cung cung vao dk kho");
            }
        }, "Staff-urgent");

        // b1: staff check vao truoc, thay het hang - waiting
        staffCheck.start();
        Thread.sleep(500);
        System.out.println("4. trang thai staff check (dang cho hang): " + staffCheck.getState()); // waiting

        // b2: staff import vao sau, nhan hang - sleep 3s (timed waiting)
        staffImport.start();
        Thread.sleep(500);
        System.out.println("5. staff import (dang nhap hang - sleep): " + staffImport.getState()); // timed waiting

        // b3: staff urgent vao sau, can gap - blocked
        staffUrgent.start();
        Thread.sleep(500);
        System.out.println("6. staff urgent (Dung cho o cua): " + staffUrgent.getState()); // blocked

        // don dep
        staffImport.join();
        staffCheck.join();
        staffUrgent.join();

        System.out.println("End demo thread lifecycle");
    }
}
