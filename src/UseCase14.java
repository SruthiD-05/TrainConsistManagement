import java.util.ArrayList;
import java.util.List;

public class UseCase14 {
    public static void main(String[] args) {

        System.out.println("=== UseCase 14 ===");

        List<Bogie> bogies = new ArrayList<>();

        try {
            bogies.add(new Bogie("Sleeper", 72));
            bogies.add(new Bogie("AC Chair", 60));

            // Invalid case
            bogies.add(new Bogie("First Class", -10));

        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nValid Bogies:");
        System.out.println(bogies);
    }
}