package com.employee;

import java.util.*;

public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee emp){
        employees.add(emp);
        System.out.println("Employee added successfully!");
    }
    public List<Employee> getEmployees(){
        return employees;  
    }

    public void viewEmployees(){
        System.out.println("\n--- Employee List ---");
        for(Employee e : employees){
            e.show();
        }
    }

    public Employee findEmployee(int id){
        for(Employee e : employees){
            if(e.getId() == id) return e;
        }
        return null;
    }

    public void deleteEmployee(int id){
        Employee emp = findEmployee(id);
        if(emp != null){
            employees.remove(emp);
            System.out.println("Employee removed!");
        } else {
            System.out.println("Employee not found!");
        }
    }
}
