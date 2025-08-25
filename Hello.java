/*
 * Name: Hello Program
 * Purpose: Get purchase amount and print sales tax in display window
 * Programmer: AKurcan
 * Date: 25AUG2025
 */

import java.util.Scanner;

public class Hello{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entier purchase amount: ");
        double purchaseAmount = input.nextDouble();
        double tax = purchaseAmount * 0.06;
        System.out.println("Sakes tax is " + (int) (tax * 100) / 100.0);
        input.close();
    }
}