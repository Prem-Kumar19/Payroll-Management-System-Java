package com.payroll.main;

import java.util.Scanner;
import com.payroll.models.*;
import com.payroll.services.PayRollSystem;

public class Main {
    public static void main(String[] args) {

        PayRollSystem system = new PayRollSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PAYROLL SYSTEM =====");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. Remove Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Update Salary");
            System.out.println("6. Add Bonus");
            System.out.println("7. Print Salary Slip");
            System.out.println("8. Show Transactions");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name1 = sc.nextLine();
                    System.out.print("Enter ID: ");
                    int id1 = sc.nextInt();
                    System.out.print("Enter Monthly Salary: ");
                    double salary = sc.nextDouble();

                    system.addEmployee(new FullTimeEmployee(name1, id1, salary));
                    System.out.println("Full-Time Employee Added!");
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name2 = sc.nextLine();
                    System.out.print("Enter ID: ");
                    int id2 = sc.nextInt();
                    System.out.print("Enter Hourly Rate: ");
                    int rate = sc.nextInt();
                    System.out.print("Enter Hours Worked: ");
                    int hours = sc.nextInt();

                    system.addEmployee(new PartTimeEmployee(name2, id2, rate, hours));
                    System.out.println("Part-Time Employee Added!");
                    break;

                case 3:
                    System.out.print("Enter Employee ID to remove: ");
                    int removeId = sc.nextInt();
                    system.removeEmployee(removeId);
                    System.out.println("Employee Removed!");
                    break;

                case 4:
                    System.out.println("\n--- Employee List ---");
                    system.displayEmployee();
                    break;

                case 5:
                    System.out.print("Enter Employee ID: ");
                    int upId = sc.nextInt();
                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();
                    system.updateSalary(upId, newSalary);
                    break;

                case 6:
                    System.out.print("Enter Employee ID: ");
                    int bonusId = sc.nextInt();
                    System.out.print("Enter Bonus Amount: ");
                    double bonus = sc.nextDouble();
                    system.addBonus(bonusId, bonus);
                    break;

                case 7:
                    System.out.print("Enter Employee ID: ");
                    int slipId = sc.nextInt();
                    system.printSalarySlip(slipId);
                    break;

                case 8:
                    System.out.println("\n--- Transactions ---");
                    system.showTransactions();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
