public class UseCase15 {
    public static void main(String[] args) {

        System.out.println("=== UseCase 15 ===");

        GoodsBogie bogie = new GoodsBogie("Rectangular", "Coal");

        try {
            System.out.println("\nAssigning cargo...");
            bogie.assignCargo("Petroleum"); // unsafe

        } catch (CargoSafetyException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Operation completed (logged).");
        }

        System.out.println("\nCurrent Bogie State:");
        System.out.println(bogie);
    }
}