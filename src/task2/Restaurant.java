package task2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Restaurant {

    Lock lock = new ReentrantLock();
    Condition condition = lock.newCondition();
    boolean buffer = false;

    public void produce() {
        lock.lock();
        try {
            while (buffer) {
                condition.await();
            }
            buffer = true;
            System.out.println("Ovqat tayyor!");
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally {
            condition.signalAll();
            lock.unlock();
        }

    }

    public void consume() {
        lock.lock();
        try {
            while (!buffer) {
                condition.await();
            }
            buffer = false;
            System.out.println("Ovqat yetkazildi!");
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally {
            condition.signalAll();
            lock.unlock();
        }

    }

}
