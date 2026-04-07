import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create list of Bogie objects
        List<UseCase7> bogies = new ArrayList<>();

        bogies.add(new UseCase7("Sleeper", 72));
        bogies.add(new UseCase7("AC Chair", 60));
        bogies.add(new UseCase7("First Class", 24));

        System.out.println("\nBefore Sorting:");
        System.out.println(bogies);

        // Sort using Comparator (by capacity)
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("\nAfter Sorting (by capacity):");
        System.out.println(bogies);
    }
}