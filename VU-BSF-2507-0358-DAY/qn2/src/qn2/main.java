/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn2;

/**
 *
 * @author DELL
 */
public class Main {

    public static void main(String[] args) {

        PaymentAccount account = new PaymentAccount();

        try {

            account.withdraw(1500);

        } catch (InsufficientFundsException e) {

            System.out.println(e.getMessage());

        }
