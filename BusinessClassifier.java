import java.util.*;
import java.util.stream.*;

public class BusinessClassifier {
    private List<Business> businesses = new ArrayList<>();
    private int nextId = 1;

    public BusinessClassifier() {
        // Auto-classify size based on revenue and employees
    }

    public void addBusiness(String name, String type, double revenue, String location, int employees) {
        String size = classifySize(revenue, employees);
        businesses.add(new Business(nextId++, name, type, size, revenue, location, employees));
        System.out.println("✅ Business added! Classified as: " + size);
    }

    // Classification logic based on revenue and employee count
    private String classifySize(double revenue, int employees) {
        if (revenue >= 500 || employees >= 250) return "Large";
        else if (revenue >= 50 || employees >= 50) return "Medium";
        else return "Small";
    }

    public void displayAll() {
        if (businesses.isEmpty()) { System.out.println("No businesses found."); return; }
        printHeader();
        businesses.forEach(System.out::println);
        printFooter();
    }

    public void filterByType(String type) {
        System.out.println("\n📂 Businesses of type: " + type);
        List<Business> filtered = businesses.stream()
                .filter(b -> b.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
        if (filtered.isEmpty()) { System.out.println("No businesses found for type: " + type); return; }
        printHeader();
        filtered.forEach(System.out::println);
        printFooter();
    }

    public void filterBySize(String size) {
        System.out.println("\n📏 " + size + " Businesses:");
        List<Business> filtered = businesses.stream()
                .filter(b -> b.getSize().equalsIgnoreCase(size))
                .collect(Collectors.toList());
        if (filtered.isEmpty()) { System.out.println("No " + size + " businesses found."); return; }
        printHeader();
        filtered.forEach(System.out::println);
        printFooter();
    }

    public void filterByLocation(String location) {
        System.out.println("\n📍 Businesses in: " + location);
        List<Business> filtered = businesses.stream()
                .filter(b -> b.getLocation().equalsIgnoreCase(location))
                .collect(Collectors.toList());
        if (filtered.isEmpty()) { System.out.println("No businesses found in: " + location); return; }
        printHeader();
        filtered.forEach(System.out::println);
        printFooter();
    }

    public void showSummary() {
        System.out.println("\n📊 BUSINESS SUMMARY REPORT");
        System.out.println("--------------------------------------------------");
        System.out.println("Total Businesses     : " + businesses.size());

        // Group by type
        Map<String, Long> byType = businesses.stream()
                .collect(Collectors.groupingBy(Business::getType, Collectors.counting()));
        System.out.println("\n📁 By Industry Type:");
        byType.forEach((type, count) -> System.out.println("   " + type + ": " + count));

        // Group by size
        Map<String, Long> bySize = businesses.stream()
                .collect(Collectors.groupingBy(Business::getSize, Collectors.counting()));
        System.out.println("\n📏 By Size:");
        bySize.forEach((size, count) -> System.out.println("   " + size + ": " + count));

        // Highest revenue
        businesses.stream()
                .max(Comparator.comparingDouble(Business::getRevenue))
                .ifPresent(b -> System.out.println("\n💰 Highest Revenue: " + b.getName() + " (₹" + b.getRevenue() + " Lakhs)"));

        // Average revenue
        double avgRevenue = businesses.stream().mapToDouble(Business::getRevenue).average().orElse(0);
        System.out.printf("📈 Average Revenue   : ₹%.2f Lakhs%n", avgRevenue);
    }

    public void deleteBusiness(int id) {
        boolean removed = businesses.removeIf(b -> b.getId() == id);
        if (removed) System.out.println("✅ Business deleted successfully!");
        else System.out.println("❌ Business with ID " + id + " not found.");
    }

    public void searchById(int id) {
        businesses.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .ifPresentOrElse(b -> { printHeader(); System.out.println(b); printFooter(); },
                        () -> System.out.println("❌ Business not found with ID: " + id));
    }

    public void showAllTypes() {
        System.out.println("\n📋 Available Industry Types:");
        businesses.stream().map(Business::getType).distinct().forEach(t -> System.out.println("  - " + t));
    }

    private void printHeader() {
        System.out.println("+------+------------------------+--------------+----------+------------+-----------------+----------+");
        System.out.println("| ID   | Name                   | Type         | Size     | Revenue(L) | Location        | Employees|");
        System.out.println("+------+------------------------+--------------+----------+------------+-----------------+----------+");
    }

    private void printFooter() {
        System.out.println("+------+------------------------+--------------+----------+------------+-----------------+----------+");
    }
}
