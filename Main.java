import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static BusinessClassifier classifier = new BusinessClassifier();

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("      BUSINESS CLASSIFICATION SYSTEM       ");
        System.out.println("============================================");

        // Sample data
        classifier.addBusiness("TechNova Solutions", "IT", 650.0, "Bangalore", 300);
        classifier.addBusiness("FreshMart Grocery", "Retail", 35.0, "Chennai", 30);
        classifier.addBusiness("HealthPlus Clinic", "Healthcare", 80.0, "Mumbai", 75);
        classifier.addBusiness("QuickBite Foods", "Food & Beverage", 20.0, "Delhi", 15);
        classifier.addBusiness("EduSpark Academy", "Education", 55.0, "Hyderabad", 60);
        classifier.addBusiness("BuildRight Constructions", "Construction", 500.0, "Pune", 280);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addBusiness();
                case 2 -> classifier.displayAll();
                case 3 -> {
                    classifier.showAllTypes();
                    String type = getString("Enter type to filter: ");
                    classifier.filterByType(type);
                }
                case 4 -> {
                    System.out.println("Sizes: Small / Medium / Large");
                    String size = getString("Enter size to filter: ");
                    classifier.filterBySize(size);
                }
                case 5 -> {
                    String loc = getString("Enter location to filter: ");
                    classifier.filterByLocation(loc);
                }
                case 6 -> {
                    int id = getInt("Enter Business ID: ");
                    classifier.searchById(id);
                }
                case 7 -> classifier.showSummary();
                case 8 -> {
                    int id = getInt("Enter Business ID to delete: ");
                    classifier.deleteBusiness(id);
                }
                case 9 -> {
                    System.out.println("Goodbye! 👋");
                    running = false;
                }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
        sc.close();
    }

    static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Business");
        System.out.println("2. View All Businesses");
        System.out.println("3. Filter by Industry Type");
        System.out.println("4. Filter by Size (Small/Medium/Large)");
        System.out.println("5. Filter by Location");
        System.out.println("6. Search by ID");
        System.out.println("7. Summary Report");
        System.out.println("8. Delete Business");
        System.out.println("9. Exit");
    }

    static void addBusiness() {
        String name = getString("Enter Business Name: ");
        String type = getString("Enter Industry Type (IT/Retail/Healthcare/etc): ");
        double revenue = getDouble("Enter Annual Revenue (in Lakhs): ");
        String location = getString("Enter Location (City): ");
        int employees = getInt("Enter Number of Employees: ");
        classifier.addBusiness(name, type, revenue, location, employees);
    }

    static String getString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static int getInt(String prompt) {
        System.out.print(prompt);
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    static double getDouble(String prompt) {
        System.out.print(prompt);
        double val = sc.nextDouble();
        sc.nextLine();
        return val;
    }
}
