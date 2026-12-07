package threads.reenterent;

import java.util.concurrent.locks.ReentrantLock;

public class BasicReEnterent {

    private static final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException {

        // Thread 1: Acquires and holds the lock
        Thread t1 = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("T1: Lock acquired");

                Thread.sleep(5000);

                System.out.println("T1: Work completed");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
                System.out.println("T1: Lock released");
            }
        });

        // Thread 2: Waits interruptibly for the lock
        Thread t2 = new Thread(() -> {
            try {
                System.out.println("T2: Trying to acquire lock");

                lock.lockInterruptibly();

                try {
                    System.out.println("T2: Lock acquired");
                    Thread.sleep(5000);
                    System.out.println("T2: Work completed");
                } finally {
                    lock.unlock();
                }

            } catch (InterruptedException e) {
                System.out.println("T2: Interrupted while waiting!");
            }
        });

        t1.start();
        Thread.sleep(500);

        t2.start();
        Thread.sleep(1000);

        // Interrupt T2 while it is waiting
        System.out.println("Main: Interrupting T2");
        t2.interrupt();

        t1.join();
        t2.join();

        System.out.println("Main: Program completed");
    }
}

//  lock.lock();
//  lock.lockInterruptibly(); - whe we apply this kind of lock - we can cancel it using  t2.interrupt() while this thread is waiting for lock
//  If a thread waits too long for a lock, cancel it instead of wasting resources.

//Java ReentrantLock – Quick Reference
//1. ReentrantLock is an explicit locking mechanism from java.util.concurrent.locks that provides thread synchronization.
//2. Reentrant: The same thread can acquire the lock multiple times without blocking itself. (same lock spread across multiple method)
//3. Lock acquisition: Use lock.lock() to acquire the lock. (inside the method. can use it with in multiple methods)
//4. Unlock: Always release the lock using unlock() inside a finally block.
//5. tryLock(): Attempts to acquire the lock without waiting; returns true or false. = > if lock is not available for a thread then return false.
//6. Fair lock: new ReentrantLock(true) gives waiting threads access approximately in FIFO order.
//7. Interruptible: lockInterruptibly() allows a waiting thread to be interrupted. - cancel waiting thread using t1.interrupt();
//8. Condition: newCondition() supports multiple wait/notify-style conditions. - ex producer and consumer
  // Condition provides functionality similar to wait() and notify(), IT allows to create multiple independent waiting conditions using the same lock.
//9. Advantage over synchronized: Provides tryLock(), fairness, interruptible locking and timed lock acquisition.
//10. Best practice: Keep critical sections small and always unlock in finally.


// Multiple threads can reach the same locking statement at nearly the same time,
// but only one passes through the lock and enters the critical section.

//    syntax
//                   lock.lock();
//                   try {
//                        Critical section
//                    updateDatabase();
//                    } finally {
//                            lock.unlock();
//                    }
