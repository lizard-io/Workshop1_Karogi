package org.example;

import java.util.Scanner;

public class Calculator2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your deposit?");
        double deposit = scanner.nextDouble();

        System.out.println("What is your interest rate?");
        double intRate = scanner.nextDouble();

        System.out.println("How long(in years) is your CD?");
        double cdLength = scanner.nextDouble();

        double r = intRate / 100;

        double futureVal =  deposit * Math.pow(1 + (r / 365), 365);

        double totalInt = futureVal - deposit;

        System.out.println("Future Value: $" + futureVal);
        System.out.println("Total Interest Earned: $" + totalInt);

    }
}
