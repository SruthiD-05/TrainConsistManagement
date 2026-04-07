
import java.util.ArrayList;
import java.util.List;

public class UseCase12 {
    public static void main(String[] args) {

        System.out.println("=== UseCase 12 ===");

        // Create goods bogies
        List<GoodsBogie> bogies = new ArrayList<>();

        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        bogies.add(new GoodsBogie("Box", "Coal"));
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));

        System.out.println("\nBogies:");
        System.out.println(bogies);

        // Safety validation rule
        boolean isSafe = bogies.stream()
                .allMatch(b -> {
                    if (b.type.equals("Cylindrical")) {
                        return b.cargo.equals("Petroleum");
                    }
                    return true;
                });

        // Output result
        if (isSafe) {
            System.out.println("\nTrain is SAFE ✅");
        } else {
            System.out.println("\nTrain is NOT SAFE ❌");
        }
    }
}