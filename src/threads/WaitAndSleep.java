package threads;

class Shared {
    synchronized void consume() throws InterruptedException {
        System.out.println("Consumer waiting...");
        wait(); // Releases lock and waits
        System.out.println("Consumer resumed");
    }

    synchronized void produce() {
        System.out.println("Producer notifying...");
        notify(); // Wakes up waiting thread
    }
}

public class WaitAndSleep {
    public static void main(String[] args) throws Exception {
        Shared obj = new Shared();

        Thread t1 = new Thread(() -> {
            try {
                obj.consume();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        t1.start();

        Thread.sleep(1000);

        synchronized (obj) {
            obj.produce();
        }
    }
}

// sleep(): Pauses the current thread for a specified time but does not release any locks it holds.
// wait(): Releases the object's monitor lock and makes the thread wait until notified (notify() / notifyAll()).
// Must be called inside a synchronized context.
