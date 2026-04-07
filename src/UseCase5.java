import java.util.LinkedHashSet;

public class UseCase5 {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // LinkedHashSet for ordered + unique bogies
        LinkedHashSet<String> train = new LinkedHashSet<>();

        // Adding bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("Cargo");
        train.add("Guard");

        // Attempt duplicate
        train.add("Sleeper");

        System.out.println("\nTrain Formation (Ordered & Unique):");
        System.out.println(train);
    }
}