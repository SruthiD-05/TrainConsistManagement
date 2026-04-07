import java.util.Arrays;

public class UseCase17 {
    public static void main(String[] args) {

        System.out.println("=== UseCase 17 ===");

        // Array of bogie names
        String[] bogieTypes = {"Sleeper", "AC Chair", "First Class", "Cargo", "Guard"};

        System.out.println("\nBefore Sorting:");
        System.out.println(Arrays.toString(bogieTypes));

        // Sorting using built-in method
        Arrays.sort(bogieTypes);

        System.out.println("\nAfter Sorting (Alphabetical):");
        System.out.println(Arrays.toString(bogieTypes));
    }
}