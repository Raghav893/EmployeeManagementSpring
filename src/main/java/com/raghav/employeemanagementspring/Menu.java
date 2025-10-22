package com.raghav.employeemanagementspring;

import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Scanner;

@Component
public class Menu {
    private final EmployeeService service;
    private final Scanner sc = new Scanner(System.in);

    public Menu(EmployeeService service) {
        this.service = service;
    }

    public void start() {
        while (true) {
            System.out.println("\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Employee by ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAll();
                case 3 -> viewById();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public void addEmployee() {
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Salary: ");
        int salary = sc.nextInt();
        sc.nextLine();
        Employee emp = new Employee(0, name, email, dept, salary);
        service.add(emp);
        System.out.println("Employee added successfully!");
    }

    private void viewAll() {
        List<Employee> list = service.getAll();
        if (list.isEmpty()) {
            System.out.println("No employees found!");
        } else {
            list.forEach(System.out::println);
        }
    }

    private void viewById() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        try {
            Employee emp = service.getById(id);
            System.out.println(emp);
        } catch (Exception e) {
            System.out.println("Employee not found!");
        }
    }

    private void deleteEmployee() {
        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();
        try {
            service.delete(id);
            System.out.println("Employee deleted successfully!");
        } catch (Exception e) {
            System.out.println("Failed to delete employee!");
        }
    }

    private void updateEmployee() {
        System.out.print("Enter Employee ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();
        try {
            Employee existing = service.getById(id);
            System.out.print("Enter New Name (" + existing.getName() + "): ");
            String name = sc.nextLine();
            if (name.isEmpty()) name = existing.getName();
            System.out.print("Enter New Email (" + existing.getEmail() + "): ");
            String email = sc.nextLine();
            if (email.isEmpty()) email = existing.getEmail();
            System.out.print("Enter New Department (" + existing.getDepartment() + "): ");
            String dept = sc.nextLine();
            if (dept.isEmpty()) dept = existing.getDepartment();
            System.out.print("Enter New Salary (" + existing.getSalary() + "): ");
            String salaryInput = sc.nextLine();
            int salary = salaryInput.isEmpty() ? existing.getSalary() : Integer.parseInt(salaryInput);
            Employee updated = new Employee(id, name, email, dept, salary);
            service.update(updated);
            System.out.println("Employee updated successfully!");
        } catch (Exception e) {
            System.out.println("Employee not found!");
        }
    }
}
