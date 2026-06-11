package task1;

import java.util.concurrent.TimeUnit;

public class Main1 {
    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter();
        for (int i = 0; i < 5000; i++) {
           new Thread( () -> {
               counter.count();
           }).start();
        }

        TimeUnit.SECONDS.sleep(5);
        System.out.println(counter.getCounter());

    }
}
