package org.example;

import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your principle?");
        double principle = scanner.nextDouble();

        System.out.println("What is your interest rate?");
        double intRate = scanner.nextDouble();

        System.out.println("How long (in years) is your loan?");
        double loanLength = scanner.nextDouble();

        double i = intRate/100/12;
        int n = (int)(loanLength * 12);

        double monthlyPayment = principle * (i * Math.pow(1 + i, n)) /
                ((Math.pow(1 + i, n) - 1));

        double totalInterest = (monthlyPayment * n) - principle;

        System.out.println("Monthly Payment: $" + monthlyPayment);
        System.out.println("Total Interest Paid: $" + totalInterest);

    }
}
