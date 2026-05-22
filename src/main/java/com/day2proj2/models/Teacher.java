package com.day2proj2.models;

public class Teacher extends Staff {

    private String subject;
    private double baseSalary;
    private double incentive;

    public Teacher(int staffId, String name, String subject,
                   double baseSalary, double incentive) {
        super(staffId, name);
        this.subject = subject;
        this.baseSalary = baseSalary;
        this.incentive = incentive;
    }

    public String getSubject() { return subject; }
    public double getBaseSalary() { return baseSalary; }
    public double getIncentive() { return incentive; }

    @Override
    public double calculateSalary() {
        return baseSalary + incentive;
    }

    @Override
    public void displayDetails() {
        System.out.println("========================================");
        System.out.println("Role        : Teacher");
        System.out.println("Staff ID    : " + getStaffId());
        System.out.println("Name        : " + getName());
        System.out.println("Subject     : " + subject);
        System.out.println("Base Salary : " + baseSalary);
        System.out.println("Incentive   : " + incentive);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println("========================================");
    }
}