package task2;

public class Main2 {
    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant();
        for (int i = 0; i < 7; i++) {
            new Thread(() -> {
                restaurant.consume();
            }).start();
        }
        for (int i = 0; i < 7; i++) {
            new Thread(() -> {
                restaurant.produce();
            }).start();
        }

    }
}
