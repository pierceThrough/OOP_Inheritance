/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AT5;

/**
 *
 * @author Admin
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("========================================\n");

        Manager mgr = new Manager("JBancruz Batumbakal", "EMP001", 50000, 15000);

        Salesperson sales = new Salesperson("Keanu Lumampas", "EMP002", 35000, 8500);

        Secretary sec = new Secretary("Natalia Felicano Silos", "EMP003", 28000);

        System.out.println("MANAGER DETAILS:");
        System.out.println("----------------");
        System.out.println("Name: " + mgr.getName());
        System.out.println("Employee Number: " + mgr.getEmployeeNumber());
        System.out.println("Basic Salary: Php" + String.format("%.2f", mgr.getBasicSalary()));
        System.out.println("Allowance: Php" + String.format("%.2f", mgr.getAllowance()));
        System.out.println("Total Salary: Php" + String.format("%.2f", mgr.calculateSalary()));
        System.out.println();

        System.out.println("SALESPERSON DETAILS:");
        System.out.println("--------------------");
        System.out.println("Name: " + sales.getName());
        System.out.println("Employee Number: " + sales.getEmployeeNumber());
        System.out.println("Basic Salary: Php" + String.format("%.2f", sales.getBasicSalary()));
        System.out.println("Commission: Php" + String.format("%.2f", sales.getCommission()));
        System.out.println("Total Salary: Php" + String.format("%.2f", sales.calculateSalary()));
        sales.takeOrder();
        System.out.println();

        System.out.println("SECRETARY DETAILS:");
        System.out.println("------------------");
        System.out.println("Name: " + sec.getName());
        System.out.println("Employee Number: " + sec.getEmployeeNumber());
        System.out.println("Basic Salary: Php" + String.format("%.2f", sec.getBasicSalary()));
        System.out.println("Total Salary: Php" + String.format("%.2f", sec.calculateSalary()));
        System.out.println();

        System.out.println("========================================");
        System.out.println("SALARY SUMMARY:");
        System.out.println("========================================");
        System.out.println("Manager (" + mgr.getName() + "): Php" + String.format("%.2f", mgr.calculateSalary()));
        System.out.println("     Basic: Php" + mgr.getBasicSalary() + " + Allowance: $" + mgr.getAllowance());
        System.out.println();
        System.out.println("SalesPerson (" + sales.getName() + "): Php" + String.format("%.2f", sales.calculateSalary()));
        System.out.println("     Basic: Php" + sales.getBasicSalary() + " + Commission: Php" + sales.getCommission());
        System.out.println();
        System.out.println("Secretary (" + sec.getName() + "): Php" + String.format("%.2f", sec.calculateSalary()));
        System.out.println("     Basic Salary Only");
        System.out.println("========================================");
    }
}
