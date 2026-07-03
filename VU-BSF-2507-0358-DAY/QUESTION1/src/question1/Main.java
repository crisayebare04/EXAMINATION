/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package question1;

/**
 *
 * @author DELL
 */
public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("Chris Ryan");

        SavingsAccount sa = new SavingsAccount("SA101", 1000, 5);
        CurrentAccount ca = new CurrentAccount("CA201", 2000, 1000);

        customer.addAccount(sa);
        customer.addAccount(ca);

        sa.deposit(500);
        sa.withdraw(300);
        sa.addInterest();

        ca.withdraw(2500);

        System.out.println("Savings Account");
        System.out.println(sa.generateStatement());

        System.out.println();

        System.out.println("Current Account");
        System.out.println(ca.generateStatement());

        System.out.println();

        System.out.println("Customer Total Worth: " + customer.totalWorth());
    }
}