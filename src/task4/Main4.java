package task4;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String password = "password123";
        int attempts = 0;
        LocalDateTime blockTime = null;

        while (true) {

            if (blockTime != null && blockTime.isAfter(LocalDateTime.now())) {
                System.out.println("Siz " + blockTime + "gacha blok qilingansiz!");
            }
            else {

                System.out.print("Parolni kiriting: ");
                String parol = scanner.nextLine();

                if (parol.equals(password)) {
                    System.out.println("Muvaffaqqiyatli yakunladingiz!");
                    return;
                }
                else {
                    System.out.println("Parol xato!");
                    attempts++;
                }
                if (attempts == 3) {
                    blockTime = LocalDateTime.now().plusHours(1);
                    attempts = 0;
                    System.out.println("1 soatga blok qilindingiz!");
                    try {
                        TimeUnit.HOURS.sleep(1);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

    }
}
