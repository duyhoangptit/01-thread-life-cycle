import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ThreadLock {
    private static final Lock bow = new ReentrantLock();
    private static final Lock arrow = new ReentrantLock();

    public static void main(String[] args) {
//        Thread bower1 = new Thread(() -> safeShoot(bow, arrow), "bower1");
//        Thread bower2 = new Thread(() -> safeShoot(arrow, bow), "bower2");
//        bower1.start();
//        bower2.start();
        new Thread(() -> attemptShoot("bower1", bow, arrow), "bower1").start();
        new Thread(() -> attemptShoot("bower2", arrow, bow), "bower2").start();
    }

    private static void safeShoot(Object obj1, Object obj2) {
        Object firstLock;
        Object secondLock;
        int fromBowHash = System.identityHashCode(obj1);
        int fromArrowHash = System.identityHashCode(obj2);
        System.out.println("Bow hash: " + fromBowHash);
        System.out.println("Arrow hash: " + fromArrowHash);
        if (fromBowHash < fromArrowHash) {
            firstLock = obj1;
            secondLock = obj2;
            System.out.println("Bow has smaller hash code, lock bow first");
        } else {
            firstLock = obj2;
            secondLock = obj1;
            System.out.println("Arrow has smaller hash code, lock arrow first");
            System.out.println("Bow and arrow have same hash code, lock bow first by default");
        }

        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + " is trying to lock firstLock...");
        System.out.println(System.identityHashCode(firstLock) + " ---> " + System.identityHashCode(secondLock));

        synchronized (firstLock) {
            System.out.println(threadName + " locked firstLock");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {}
            System.out.println(threadName + " is trying to lock secondLock...");
            synchronized (secondLock) {
                System.out.println(threadName + " locked secondLock");
            }
        }
    }

    private static void attemptShoot(String name, Lock firstLock, Lock secondLock) {
        while (true) {
            // b1: Thu lay khoa thu nhat
            if (firstLock.tryLock()) {
                System.out.println(name + " locked firstLock" + getLockName(firstLock));
                try {
                    Thread.sleep(100);

                    // b2: Thu lay khoa thu hai
                    if (secondLock.tryLock()) {
                        try {
                            System.out.println(name + "da cam dk " + getLockName(secondLock));
                            System.out.println(name + " ban");
                            return;
                        } finally {
                            secondLock.unlock();
                        }
                    } else {
                        System.out.println(name + " khong lay dk mon thu 2, nha ra de nhuong");
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    // nha khoa 1 de tranh ket cho nguoi khac
                    firstLock.unlock();
                }
            }

            // doi mot chut roi thu lai de tranh tranh chap qua nhanh
            try {
                Thread.sleep((long) (Math.random() * 100));
            } catch (InterruptedException e) {}
        }

    }

    private static String getLockName(Lock lockObj) {
        return lockObj == null ? "null" : lockObj.toString();
    }
}
