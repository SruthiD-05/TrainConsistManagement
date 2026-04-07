import java.util.HashSet;
import java.util.Set;

public class UseCase3 {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // HashSet for unique bogie IDs
        Set<Integer> bogieIds = new HashSet<>();

        // Adding bogie IDs
        System.out.println("\nAdding Bogie IDs:");

        boolean added1 = bogieIds.add(101);
        boolean added2 = bogieIds.add(102);
        boolean added3 = bogieIds.add(103);
        boolean added4 = bogieIds.add(101); // duplicate

        System.out.println("Added 101: " + added1);
        System.out.println("Added 102: " + added2);
        System.out.println("Added 103: " + added3);
        System.out.println("Added 101 again (duplicate): " + added4);

        // Display unique bogie IDs
        System.out.println("\nUnique Bogie IDs:");
        System.out.println(bogieIds);
    }
}