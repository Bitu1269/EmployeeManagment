package com.employee;

import org.junit.Test;

public class EmployeeTest {

    @Test
    public void testEmployeeCreation() {
        Employee emp = new Employee(1, "TestUser", 30000);

        assert emp.getId() == 1;
        assert emp.getName().equals("TestUser");
        assert emp.getSalary() == 30000;
    }

    @Test
    public void testUpdateEmployee() {
        Employee emp = new Employee(2, "Ravi", 25000);

        emp.setName("Ravi Kumar");
        emp.setSalary(27000);

        assert emp.getName().equals("Ravi Kumar");
        assert emp.getSalary() == 27000;
    }
}
