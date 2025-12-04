package com.employee;

public class SalaryService {

    public double calculateSalary(double baseSalary, int presentDays){
        double daily = baseSalary / 30;
        return daily * presentDays;
    }

    public void printSalarySlip(Employee emp, int presentDays){
        double finalSalary = calculateSalary(emp.getSalary(), presentDays);

        System.out.println("\n--- Salary Slip ---");
        System.out.println("Employee: " + emp.getName());
        System.out.println("Base Salary: ₹" + emp.getSalary());
        System.out.println("Present Days: " + presentDays);
        System.out.println("Final Salary: ₹" + finalSalary);
    }
}
