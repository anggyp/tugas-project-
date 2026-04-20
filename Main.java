public class Main {
    public static void main(String[] args) {

        // Food Orders (Integer, Double)
        OrderRepository<Integer, Double> foodRepo = new OrderRepository<>();

        foodRepo.addOrder(new Order<>(1, 15000.5, "Food"));
        foodRepo.addOrder(new Order<>(2, 25000.0, "Food"));

        System.out.println("=== Food Orders ===");
        foodRepo.displayOrders();
        System.out.println("Total: " + foodRepo.getTotalPrice());
        System.out.println("Max: " + foodRepo.getMaxPriceOrder());

        System.out.println();

        // Electronics Orders (String, Integer)
        OrderRepository<String, Integer> electronicRepo = new OrderRepository<>();

        electronicRepo.addOrder(new Order<>("E01", 5000000, "Electronics"));
        electronicRepo.addOrder(new Order<>("E02", 7500000, "Electronics"));

        System.out.println("=== Electronics Orders ===");
        electronicRepo.displayOrders();
        System.out.println("Total: " + electronicRepo.getTotalPrice());
        System.out.println("Max: " + electronicRepo.getMaxPriceOrder());
    }
}
