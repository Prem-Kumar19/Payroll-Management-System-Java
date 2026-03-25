package com.payroll.models;

public class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public void setSalary(double amount) {
        this.monthlySalary = amount;
    }

    @Override
    public void printSalarySlip() {
        System.out.println("\n----- SALARY SLIP -----");
        System.out.println("Employee Type : Full-Time");
        System.out.println("Name          : " + getName());
        System.out.println("ID            : " + getId());
        System.out.println("Monthly Salary: " + monthlySalary);
        System.out.println("Total Salary  : " + calculateSalary());
        System.out.println("------------------------\n");
    }

}
