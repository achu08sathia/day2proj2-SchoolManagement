package com.day2proj2.services;

import java.util.ArrayList;
import java.util.List;

import com.day2proj2.models.Staff;

public class StaffService {

    private List<Staff> staffList = new ArrayList<>();

    
    public void addStaff(Staff staff) {
        staffList.add(staff);
        System.out.println(staff.getName() + " added successfully.");
    }

    
    public void displayAllStaff() {
        System.out.println("\n====== ALL STAFF DETAILS ======\n");
        if (staffList.isEmpty()) {
            System.out.println("No staff found.");
            return;
        }
        for (Staff staff : staffList) {
            staff.displayDetails();
            System.out.println();
        }
    }

    
    public void calculateTotalPayout() {
        double total = 0;
        for (Staff staff : staffList) {
            total += staff.calculateSalary();
        }
        System.out.println("========================================");
        System.out.println("Total Staff Count  : " + staffList.size());
        System.out.println("Total Salary Payout: Rs. " + total);
        System.out.println("========================================");
    }
}