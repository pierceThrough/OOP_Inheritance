/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AT5;

/**
 *
 * @author Admin
 */
public class Salesperson extends Employee {

    private double commission;

    
    public Salesperson(String name, String employee_number, double basicSalary, double commission) {
        super(name, employee_number, basicSalary);
        this.commission = commission;
        this.name = name;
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

    public double getCommission() {
        return commission;
    }

    public void takeOrder() {
        System.out.println(name + " is taking an order from customer.");
    }

    
    public double calculateSalary() {
        return basicSalary + commission;
    }
}
