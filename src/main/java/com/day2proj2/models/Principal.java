package com.day2proj2.models;

public class Principal extends Teacher {

    private double allowance;

    public Principal(int staffId, String name, String subject,
                     double baseSalary, double incentive, double allowance) {
        super(staffId, name, subject, baseSalary, incentive);
        this.allowance = allowance;
    }

    public double getAllowance() { return allowance; }

    @Override
    public double calculateSalary() {
        
        return super.calculateSalary() + allowance;
    }

    @Override
    public void displayDetails() {
        System.out.println("========================================");
        System.out.println("Role        : Principal");
        System.out.println("Staff ID    : " + getStaffId());
        System.out.println("Name        : " + getName());
        System.out.println("Subject     : " + getSubject());
        System.out.println("Base Salary : " + getBaseSalary());
        System.out.println("Incentive   : " + getIncentive());
        System.out.println("Allowance   : " + allowance);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println("========================================");
    }
}