public class Business {
    private int id;
    private String name;
    private String type;       // e.g., Retail, IT, Healthcare
    private String size;       // Small, Medium, Large
    private double revenue;    // Annual revenue in lakhs
    private String location;
    private int employeeCount;

    public Business(int id, String name, String type, String size, double revenue, String location, int employeeCount) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.size = size;
        this.revenue = revenue;
        this.location = location;
        this.employeeCount = employeeCount;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getSize() { return size; }
    public double getRevenue() { return revenue; }
    public String getLocation() { return location; }
    public int getEmployeeCount() { return employeeCount; }

    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setSize(String size) { this.size = size; }
    public void setRevenue(double revenue) { this.revenue = revenue; }
    public void setLocation(String location) { this.location = location; }
    public void setEmployeeCount(int employeeCount) { this.employeeCount = employeeCount; }

    @Override
    public String toString() {
        return String.format("| %-4d | %-22s | %-12s | %-8s | %-10.2f | %-15s | %-8d |",
                id, name, type, size, revenue, location, employeeCount);
    }
}
