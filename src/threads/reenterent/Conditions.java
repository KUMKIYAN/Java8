package threads.reenterent;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;

public class Conditions {

    static ReentrantLock lock = new ReentrantLock();

    static Condition bufferFull = lock.newCondition();
    static Condition bufferEmpty = lock.newCondition();

    static boolean itemAvailable = false;

    public static void main(String[] args) {

        Thread producer = new Thread(Conditions::produce);
        Thread consumer = new Thread(Conditions::consume);

        consumer.start();
        producer.start();
    }

    static void produce() {
        lock.lock();

        try {
            while (itemAvailable) {
                bufferFull.await();
            }

            System.out.println("Producer: Item produced");
            itemAvailable = true;

            bufferEmpty.signal();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }

    static void consume() {
        lock.lock();

        try {
            while (!itemAvailable) {
                bufferEmpty.await();
            }

            System.out.println("Consumer: Item consumed");
            itemAvailable = false;

            bufferFull.signal();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }
}
