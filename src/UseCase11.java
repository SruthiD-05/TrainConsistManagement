import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class UseCase11 {
    public static void main(String[] args) {

        System.out.println("=== UseCase 11 ===");

        Scanner sc = new Scanner(System.in);

        // Input from user
        System.out.print("Enter Train ID (format: TRN-1234): ");
        String trainId = sc.nextLine();

        System.out.print("Enter Cargo Code (format: PET-AB): ");
        String cargoCode = sc.nextLine();

        // Regex patterns
        String trainRegex = "TRN-\\d{4}";
        String cargoRegex = "PET-[A-Z]{2}";

        // Compile patterns
        Pattern trainPattern = Pattern.compile(trainRegex);
        Pattern cargoPattern = Pattern.compile(cargoRegex);

        // Create matchers
        Matcher trainMatcher = trainPattern.matcher(trainId);
        Matcher cargoMatcher = cargoPattern.matcher(cargoCode);

        // Validation
        if (trainMatcher.matches()) {
            System.out.println("Train ID is valid ✅");
        } else {
            System.out.println("Train ID is invalid ❌");
        }

        if (cargoMatcher.matches()) {
            System.out.println("Cargo Code is valid ✅");
        } else {
            System.out.println("Cargo Code is invalid ❌");
        }

        sc.close();
    }
}