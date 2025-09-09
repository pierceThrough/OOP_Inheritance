/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AT5;

/**
 *
 * @author Admin
 */
public class Manager extends Employee {

    private double allowance;

    
    public Manager(String name, String employee_number, double basicSalary, double allowance) {
        super(name, employee_number, basicSalary);
        this.allowance = allowance;
        this.name = name;
        this.employee_number = employee_number;
        this.basicSalary = basicSalary;
    }

   
    public String getName() {
        return name;
    }

    public String getEmployeeNumber() {
        return employee_number;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getAllowance() {
        return allowance;
    }

    
    public double calculateSalary() {
        return basicSalary + allowance;
    }
}
