/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AT5;

/**
 *
 * @author Admin
 */
public class Employee extends Person {

    protected String name;
    protected String employee_number;
    protected double basicSalary;


    public Employee(String name, String employee_number, double basicSalary) {
        super(name);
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
}
