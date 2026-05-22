package com.day2proj2.models;

public class Intern extends Staff {

    private double stipend;

    public Intern(int staffId, String name, double stipend) {
        super(staffId, name);
        this.stipend = stipend;
    }

    public double getStipend() { return stipend; }

    @Override
    public double calculateSalary() {
        
        return stipend;
    }

    @Override
    public void displayDetails() {
        System.out.println("========================================");
        System.out.println("Role        : Intern");
        System.out.println("Staff ID    : " + getStaffId());
        System.out.println("Name        : " + getName());
        System.out.println("Stipend     : " + stipend);
        System.out.println("Tax         : Zero");
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println("========================================");
    }
}