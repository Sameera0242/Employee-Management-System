
public class Manager extends Employee {

    Manager(int employeeID, String name, String department) {

        super(employeeID, name, department);
    }

    // Method overriding
    @Override
    double calculateSalary() {

        return 80000;
    }
}
