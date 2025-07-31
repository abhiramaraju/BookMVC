package default_package;

import java.util.Scanner;

import controller.EmployeeController;
public class Main {
	public static void main(String[] args)
	{
		EmployeeController controller = new EmployeeController();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> controller.addEmployee();
                case 2 -> controller.viewEmployees();
                case 3 -> controller.updateEmployee();
                case 4 -> controller.deleteEmployee();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        sc.close();
	}
}
