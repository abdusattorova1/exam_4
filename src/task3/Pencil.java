package task3;

import task2.Restaurant;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Pencil {

    Lock lock = new ReentrantLock();

    public void write() {

        // problem:
//        lock.lock();
//        System.out.println(Thread.currentThread().getName() + " ruchkani oldi");
//        try {
//            Thread.sleep(300);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        System.out.println(Thread.currentThread().getName() + " ruchkani qo'ydi");
//        lock.unlock();

        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName() +  " ruchkani oldi");
            Thread.sleep(300);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        finally {
            System.out.println(Thread.currentThread().getName() +  " ruchkani qo'ydi");
            lock.unlock();
        }

    }

}
