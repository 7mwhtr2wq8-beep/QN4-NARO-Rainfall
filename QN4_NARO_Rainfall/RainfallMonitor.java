import java.util.Random;

public class RainfallMonitor {
    public static void main(String[] args) {
        final int DAYS = 30;
        final double WET_DAY_THRESHOLD = 30.0;
        final double DRY_LIMIT = 300.0;
        final double FLOOD_LIMIT = 600.0;

        double[] rainfall = new double[DAYS];
        Random random = new Random();

        // (i) Generate 30 random daily rainfall readings between 0 and 60 mm
        for (int day = 0; day < DAYS; day++) {
            rainfall[day] = random.nextDouble() * 60.0; // 0.0 to 60.0 mm
        }

        // Display daily readings
        System.out.println("Daily Rainfall Readings (mm):");
        for (int day = 0; day < DAYS; day++) {
            System.out.printf("Day %2d: %.2f mm%n", (day + 1), rainfall[day]);
        }

        // (ii) Compute total and average monthly rainfall
        double total = 0.0;
        for (int day = 0; day < DAYS; day++) {
            total += rainfall[day];
        }
        double average = total / DAYS;

        // (iii) Count wet days (rainfall > 30 mm)
        int wetDays = 0;
        for (int day = 0; day < DAYS; day++) {
            if (rainfall[day] > WET_DAY_THRESHOLD) {
                wetDays++;
            }
        }

        // Display summary
        System.out.println("\n--- Monthly Summary ---");
        System.out.printf("Total rainfall: %.2f mm%n", total);
        System.out.printf("Average daily rainfall: %.2f mm%n", average);
        System.out.println("Number of wet days (>30 mm): " + wetDays);

        // (iv) Classify the month
        String classification;
        if (total <= DRY_LIMIT) {
            classification = "Dry";
        } else if (total < FLOOD_LIMIT) {
            classification = "Normal";
        } else {
            classification = "Flood-risk";
        }

        System.out.println("Month classification: " + classification);
    }
}
