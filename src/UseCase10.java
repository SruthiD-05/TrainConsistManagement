import java.util.ArrayList;
import java.util.List;

public class UseCase10 {
    public static void main(String[] args) {

        System.out.println("=== UseCase 10 ===");

        // Reuse Bogie list
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 60));
        bogies.add(new Bogie("First Class", 24));

        System.out.println("\nBogies:");
        System.out.println(bogies);

        // Map + Reduce (sum of capacities)
        int totalCapacity = bogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);

        System.out.println("\nTotal Seating Capacity: " + totalCapacity);
    }
}