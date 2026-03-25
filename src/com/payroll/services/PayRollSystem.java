package com.payroll.services;

import java.util.*;
import com.payroll.models.*;

public class PayRollSystem {

    private ArrayList<Employee> employeeList;
    private ArrayList<Transaction> transactions;

    public PayRollSystem() {
        employeeList = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }

    public void removeEmployee(int id) {
        employeeList.removeIf(emp -> emp.getId() == id);
    }

    public void displayEmployee() {
        for (Employee emp : employeeList) {
            System.out.println(emp);
        }
    }

    //SEARCH
    public Employee findEmployee(int id) {
        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    //UPDATE SALARY
    public void updateSalary(int id, double newSalary) {
        Employee emp = findEmployee(id);
        if (emp != null) {
            emp.setSalary(newSalary);
            transactions.add(new Transaction(id, newSalary, "Salary Updated"));
        } else {
            System.out.println("Employee not found!");
        }
    }

    //ADD BONUS
    public void addBonus(int id, double bonus) {
        Employee emp = findEmployee(id);
        if (emp != null) {
            double newSalary = emp.calculateSalary() + bonus;
            emp.setSalary(newSalary);
            transactions.add(new Transaction(id, bonus, "Bonus Added"));
        }
    }

    //SALARY SLIP
    public void printSalarySlip(int id) {
        Employee emp = findEmployee(id);
        if (emp != null) {
            emp.printSalarySlip();
        } else {
            System.out.println("Employee not found!");
        }
    }

    //SHOW TRANSACTIONS
    public void showTransactions() {
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}
