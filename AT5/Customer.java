/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AT5;

/**
 *
 * @author Admin
 */
public class Customer extends Person {

    private String address;
    private double budget;


    public Customer(String name, String address, double budget) {
        super(name);
        this.address = address;
        this.budget = budget;
    }

   
    public String getName() {
        return name;
    }

    public void purchase() {
        System.out.println(name + " is making a purchase.");
    }

    public double getBudget() {
        return budget;
    }
}
