/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AT5;

/**
 *
 * @author Admin
 */
public class Secretary extends Employee {

    public Secretary(String name, String employee_number, double basicSalary) {
        super(name, employee_number, basicSalary);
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

    public double calculateSalary() {
        return basicSalary;
    }
}
