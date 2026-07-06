public class Main {
    public static void main(String[] args) {
        EmployeeI employee = new EmployeeI("Jane Smith", 456, 60000.0);
        Manager manager = new Manager("John Doe", 123, 75000.0, 10);
        
        System.out.println("Employee Information:");
        employee.displayInfo();

        System.out.println("\nManager Information:");
        manager.displayInfo();
    }
}