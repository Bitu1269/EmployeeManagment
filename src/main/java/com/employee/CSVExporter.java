package com.employee;

import java.io.*;
import java.util.*;

public class CSVExporter {

    public void exportEmployees(List<Employee> employees){
        try {
            FileWriter fw = new FileWriter("employees.csv");
            fw.write("ID,Name,Salary\n");

            for(Employee e : employees){
                fw.write(e.getId() + "," + e.getName() + "," + e.getSalary() + "\n");
            }

            fw.close();
            System.out.println("CSV exported as employees.csv");

        } catch(Exception e){
            System.out.println("Error exporting CSV: " + e.getMessage());
        }
    }
}
