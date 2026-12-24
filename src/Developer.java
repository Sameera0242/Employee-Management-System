
public class Developer extends Employee {

    Developer(int employeeID, String name, String department) {

        super(employeeID, name, department);
    }

    // Method overriding
    @Override
    double calculateSalary() {

        return 60000;
    }
}

