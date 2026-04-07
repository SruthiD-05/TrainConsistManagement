import java.util.*;
import java.util.stream.Collectors;

public class UseCase9 {
    public static void main(String[] args) {

        System.out.println("=== UseCase 9 ===");

        // Reuse Bogie list
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 60));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Sleeper", 70)); // another sleeper
        bogies.add(new Bogie("AC Chair", 55));

        System.out.println("\nOriginal Bogies:");
        System.out.println(bogies);

        // Group by bogie name (type)
        Map<String, List<Bogie>> grouped = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.name));

        System.out.println("\nGrouped Bogies:");
        for (Map.Entry<String, List<Bogie>> entry : grouped.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}