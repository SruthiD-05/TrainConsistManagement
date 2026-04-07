import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UseCase8 {
    public static void main(String[] args) {

        System.out.println("=== UseCase 8 ===");

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 60));
        bogies.add(new Bogie("First Class", 24));

        System.out.println("\nOriginal Bogies:");
        System.out.println(bogies);

        // Stream filtering (capacity > 60)
        List<Bogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        System.out.println("\nFiltered Bogies (capacity > 60):");
        System.out.println(filteredBogies);
    }
}