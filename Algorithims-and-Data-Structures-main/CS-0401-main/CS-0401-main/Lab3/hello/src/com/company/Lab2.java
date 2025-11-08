package com.company;
import java.text.DecimalFormat;
import java.util.Scanner;
public class Lab2 {
    private static DecimalFormat df = new DecimalFormat("0.000");
    private static int lastDigit (int num)
    {
        return(num % 10);
    }
    private static int secLastDigit (int num)
    {
        num /= 10;
        return num % 10;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num;
        double dval;
        System.out.print("Enter an integar:");
        num = input.nextInt();
        System.out.println("The ones digit of " + num + " is " + lastDigit(num));
        System.out.println("The tens digit of " + num + " is "+ secLastDigit(num));
        System.out.print("Enter a double:");
        dval = input.nextDouble();
        System.out.println("The value of the double is " + dval);
        System.out.println("The value rounded to three decimal places is " + df.format(dval));
    }
}