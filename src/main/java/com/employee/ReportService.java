package com.employee;

import java.util.*;

public class ReportService {

    public void generateReport(List<Employee> employees){
        System.out.println("\n--- Employee Report ---");
        System.out.println("Total Employees: " + employees.size());

        double highest = 0, lowest = Double.MAX_VALUE;
        String highName = "", lowName = "";

        for(Employee e : employees){
            if(e.getSalary() > highest){
                highest = e.getSalary();
                highName = e.getName();
            }
            if(e.getSalary() < lowest){
                lowest = e.getSalary();
                lowName = e.getName();
            }
        }

        System.out.println("Highest Salary: " + highName + " (₹" + highest + ")");
        System.out.println("Lowest Salary: " + lowName + " (₹" + lowest + ")");
    }
}
