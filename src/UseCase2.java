import java.util.ArrayList;
import java.util.List;

public class UseCase2
{
    public static void main(String[] args) {

        // UC1: Initialization
        System.out.println("=== Train Consist Management App ===");
        List<String> trainConsist = new ArrayList<>();
        System.out.println("Train initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());

        // UC2: Add Passenger Bogies
        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");

        System.out.println("\nAfter Adding Bogies:");
        System.out.println(trainConsist);

        // Remove a bogie
        trainConsist.remove("AC Chair");

        System.out.println("\nAfter Removing 'AC Chair':");
        System.out.println(trainConsist);

        // Check existence
        boolean exists = trainConsist.contains("Sleeper");
        System.out.println("\nIs 'Sleeper' present? " + exists);

        // Final state
        System.out.println("\nFinal Train Consist:");
        System.out.println(trainConsist);
    }
}