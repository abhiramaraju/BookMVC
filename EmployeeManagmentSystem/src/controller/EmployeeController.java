package controller;

import view.EmployeeView;
import model.Employee;
import java.util.*;

public class EmployeeController {
    ArrayList<Employee> empList = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    EmployeeView view=new EmployeeView();

    public void addEmployee() {
        System.out.println("Enter employee id:");
        String id = sc.nextLine();
        System.out.println("Enter employee name:");
        String name = sc.nextLine();
        System.out.println("Enter dept :");
        String dept = sc.nextLine();
        System.out.println("Enter mobNo:");
        String mobNo = sc.nextLine();
        System.out.println("Enter experience:");
        int exp = sc.nextInt();
        sc.nextLine(); // Consume leftover newline

        empList.add(new Employee(id, name, dept, mobNo, exp));
        System.out.println("Employee added successfully.");
    }

    public void viewEmployees() {
        if (empList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee emp : empList) {
            view.display(emp);
            System.out.println();
        }
    }

    public void updateEmployee() {
        System.out.print("Enter Employee ID to update: ");
        String id = sc.nextLine();
        for (Employee emp : empList) {
            if (emp.getId().equals(id)) {
                System.out.print("New Name: ");
                emp.setName(sc.nextLine());
                System.out.print("New Department: ");
                emp.setDept(sc.nextLine());
                System.out.print("New Mobile Number: ");
                emp.setMobNo(sc.nextLine());
                System.out.print("New Experience (in years): ");
                emp.setExp(sc.nextInt());
                sc.nextLine();
                System.out.println("Employee updated.");
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    public void deleteEmployee() {
    	System.out.print("Enter Employee ID to delete: ");
        String id = sc.nextLine();
        
        for (int i = 0; i < empList.size(); i++) {
            if (empList.get(i).getId().equals(id)) {
                empList.remove(i);
                System.out.println("Employee deleted.");
                return;
            }
        }
        System.out.println("Employee not found.");
    }
}
