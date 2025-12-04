package com.employee;

import java.util.*;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        EmployeeService empService = new EmployeeService();
        AttendanceService attService = new AttendanceService();
        SalaryService salaryService = new SalaryService();
        ReportService reportService = new ReportService();
        CSVExporter csv = new CSVExporter();

        System.out.println("=== Employee Management System ===");

        // Login
        System.out.print("Enter username: ");
        String u = sc.nextLine();

        System.out.print("Enter password: ");
        String p = sc.nextLine();

        User user = userService.login(u, p);

        if(user == null){
            System.out.println("Invalid login!");
            return;
        }

        System.out.println("Login successful! Role: " + user.getRole());

        if(user.getRole().equals("admin")){
            adminMenu(sc, empService, attService, salaryService, reportService, csv);
        } else {
            System.out.println("Welcome employee!");
        }
    }

    public static void adminMenu(Scanner sc, EmployeeService empService,
                                 AttendanceService attService,
                                 SalaryService salaryService,
                                 ReportService reportService,
                                 CSVExporter csv){

        while(true){
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Delete Employee");
            System.out.println("4. Mark Attendance");
            System.out.println("5. Salary Slip");
            System.out.println("6. Export CSV");
            System.out.println("7. Reports");
            System.out.println("8. Exit");

            System.out.print("Enter option: ");
            int ch = sc.nextInt();

            switch(ch){

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();

                    empService.addEmployee(new Employee(id, name, sal));
                    break;

                case 2:
                    empService.viewEmployees();
                    break;

                case 3:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    empService.deleteEmployee(did);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int aid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Status (Present/Absent): ");
                    String status = sc.nextLine();
                    attService.markAttendance(aid, status);
                    break;

                case 5:
                    System.out.print("Enter Employee ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Enter Present Days: ");
                    int pd = sc.nextInt();
                    Employee emp = empService.findEmployee(sid);

                    if(emp != null){
                        salaryService.printSalarySlip(emp, pd);
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 6:
                    csv.exportEmployees(empService.getEmployees());
                    break;

                case 7:
                    reportService.generateReport(empService.getEmployees());
                    break;

                case 8:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
