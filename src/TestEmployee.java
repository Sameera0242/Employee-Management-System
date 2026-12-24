
public class TestEmployee {

    public static void main(String[] args) {

        // Creating objects
        Employee emp1 = new Manager(
                101, "John", "Management"
        );

        Employee emp2 = new Developer(
                102, "David", "IT"
        );

        // Salary calculation
        System.out.println("Manager Salary: " +
                emp1.calculateSalary());

        System.out.println("Developer Salary: " +
                emp2.calculateSalary());

        // Searching by name
        System.out.println("\nSearching by name:");

        emp1.search("John");

        // Searching by name and department
        System.out.println("\nSearching by name and department:");

        emp2.search("David", "IT");

        // Display employee details
        System.out.println("\nEmployee Details:");

        emp1.displayDetails();
        System.out.println();

        emp2.displayDetails();

        // Display company details
        System.out.println("\nCompany Information:");

        System.out.println("Company Name: " +
                Company.companyName);

        System.out.println("Total Employees: " +
                Company.totalEmployees);
    }
}
