package threads.reenterent;

import java.util.concurrent.locks.ReentrantLock;

public class TryLockExample {

    static ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(TryLockExample::task1); // change it task2 = to understand better
        Thread t2 = new Thread(TryLockExample::task2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }

    // Thread 1
    static void task1() {
        lock.lock();
        try {
            System.out.println("T1 acquired lock");
            Thread.sleep(100);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } finally {
            lock.unlock();
            System.out.println("T1 released lock");
        }
    }

    // Thread 2
    static void task2() {
        try {
            Thread.sleep(500);

            if (lock.tryLock()) {
                try {
                    System.out.println("T2 acquired lock");
                    Thread.sleep(500);
                } finally {
                    System.out.println("T2 released lock");
                    lock.unlock();
                }
            } else {
                System.out.println("T2: Lock unavailable, doing other work");
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
