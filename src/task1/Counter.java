package task1;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Counter {

    Lock lock = new ReentrantLock();
    private int counter = 0;

    public void count() {
        lock.lock();
        try {
            counter+=1;
        } finally {
            lock.unlock();
        }
    }

    public int getCounter() {
        return counter;
    }
}
