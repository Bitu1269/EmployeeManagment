package com.employee;

import java.util.*;

public class AttendanceService {

    private Map<Integer, List<String>> attendance = new HashMap<>();

    public void markAttendance(int empId, String status){
        attendance.putIfAbsent(empId, new ArrayList<>());
        attendance.get(empId).add(status);
        System.out.println("Attendance marked: " + status);
    }

    public void viewAttendance(int empId){
        System.out.println("Attendance for Employee ID: " + empId);
        if(attendance.containsKey(empId)){
            for(String s : attendance.get(empId)){
                System.out.println(s);
            }
        } else {
            System.out.println("No attendance found.");
        }
    }
}
