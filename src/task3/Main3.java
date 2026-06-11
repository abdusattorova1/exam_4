package task3;

import java.util.concurrent.TimeUnit;

import static java.lang.Thread.sleep;

public class Main3 {
    public static void main(String[] args) {
        Pencil pencil = new Pencil();

        for (int i = 1; i <= 5; i++) {
            new Thread(() -> {
                pencil.write();
                try { sleep(100);}
                catch (InterruptedException e) { throw new RuntimeException(e); }
            }, "Student " + i ).start();
        }

    }
}
