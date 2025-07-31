package view;

import model.Employee;

public class EmployeeView {
    public void display(Employee e) {
        System.out.println("Employee ID: " + e.getId());
        System.out.println("Employee Name: " + e.getName());
        System.out.println("Employee Dept: " + e.getDept());
        System.out.println("Employee Phnno: " + e.getMobNo());
        System.out.println("Employee Experience: " + e.getExp());
        System.out.println("---------------------------------");
    }
}
