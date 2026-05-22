package com.day2proj2.models;

public class AdminStaff extends Staff {

    private double baseSalary;
    private int overtimeHours;
    private double hourlyRate;

    public AdminStaff(int staffId, String name, double baseSalary,
                      int overtimeHours, double hourlyRate) {
        super(staffId, name);
        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
        this.hourlyRate = hourlyRate;
    }

    public double getBaseSalary() { return baseSalary; }
    public int getOvertimeHours() { return overtimeHours; }
    public double getHourlyRate() { return hourlyRate; }

    @Override
    public double calculateSalary() {
        return baseSalary + (overtimeHours * hourlyRate);
    }

    @Override
    public void displayDetails() {
        System.out.println("========================================");
        System.out.println("Role          : Admin Staff");
        System.out.println("Staff ID      : " + getStaffId());
        System.out.println("Name          : " + getName());
        System.out.println("Base Salary   : " + baseSalary);
        System.out.println("Overtime Hours: " + overtimeHours);
        System.out.println("Hourly Rate   : " + hourlyRate);
        System.out.println("Total Salary  : " + calculateSalary());
        System.out.println("========================================");
    }
}