import java.util.Random;

//*QUESTION 4(a) */
public class RainfallLoopDemo {

    public static void main(String[] args) {
        System.out.println("=== Using a FOR loop ===");
        recordWithForLoop();

        System.out.println("\n=== Using a WHILE loop ===");
        recordWithWhileLoop();
    }

    // FOR LOOP
    public static void recordWithForLoop() {
        double[] rainfall = new double[30];
        Random random = new Random();

        for (int day = 0; day < 30; day++) {
            rainfall[day] = random.nextDouble() * 60.0; // simulated reading
            System.out.printf("Day %2d: %.2f mm%n", (day + 1), rainfall[day]);
        }
    }

    // WHILE LOOP:
    public static void recordWithWhileLoop() {
        double[] rainfall = new double[30];
        Random random = new Random();
        int day = 0;

        while (day < 30) {
            rainfall[day] = random.nextDouble() * 60.0; // simulated reading
            System.out.printf("Day %2d: %.2f mm%n", (day + 1), rainfall[day]);
            day++;
        }
    }
}
