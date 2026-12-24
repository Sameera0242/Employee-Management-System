public class Employee {

        final int employeeID;
        String name;
        String department;

        // Constructor
        Employee(int employeeID, String name, String department) {

            this.employeeID = employeeID;
            this.name = name;
            this.department = department;

            Company.totalEmployees++;
        }

        // Calculate salary
        double calculateSalary() {
            return 30000;
        }

        // Method overloading - search by name
        void search(String name) {

            if (this.name.equals(name)) {
                System.out.println("Employee Found: " + this.name);
            } else {
                System.out.println("Employee not found");
            }
        }

        // Method overloading - search by name and department
        void search(String name, String department) {

            if (this.name.equals(name) &&
                    this.department.equals(department)) {

                System.out.println("Employee Found: " + this.name);
                System.out.println("Department: " + this.department);

            } else {
                System.out.println("Employee not found");
            }
        }

        // Display employee details
        void displayDetails() {

            System.out.println("Employee ID: " + employeeID);
            System.out.println("Name: " + name);
            System.out.println("Department: " + department);
        }
    }


