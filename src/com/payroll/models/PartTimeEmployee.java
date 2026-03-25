package com.payroll.models;

public class PartTimeEmployee extends Employee {
    private int hourlyrate;
    private int hourlywork;

    public PartTimeEmployee(String name, int id, int hourlyrate, int hourlywork) {
        super(name, id);
        this.hourlyrate = hourlyrate;
        this.hourlywork = hourlywork;
    }

    @Override
    public double calculateSalary() {
        return hourlyrate * hourlywork;
    }

    @Override
public void setSalary(double amount) {
    this.hourlyrate = (int) amount;
}


    @Override
    public void printSalarySlip() {
        System.out.println("\n----- SALARY SLIP -----");
        System.out.println("Employee Type : Part-Time");
        System.out.println("Name          : " + getName());
        System.out.println("ID            : " + getId());
        System.out.println("Hourly Rate   : " + hourlyrate);
        System.out.println("Hours Worked  : " + hourlywork);
        System.out.println("Total Salary  : " + calculateSalary());
        System.out.println("------------------------\n");
    }

}
