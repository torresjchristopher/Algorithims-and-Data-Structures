package com.company;

import java.util.Scanner;

public class Lab3
{
    public static void main(String[] args)
    {
        Scanner inScan = new Scanner(System.in);

        System.out.println("(Type a number less than or equal to one for b to quit the program)");
        System.out.print("Enter an integer value for b that is greater than 1: ");
        int b = inScan.nextInt();
        if (b <= 1) { return; }

        System.out.print("Enter a positive integer value for x: ");
        int x = inScan.nextInt();

        if (x <= 0)
        {
            do
            {
                System.out.print("Please enter a valid integer value for x: ");
                x = inScan.nextInt();
            }

            while (x<=0);
        }

        if (x > 0)
        {
                int floor = x/b;
                System.out.print("The floor is: " + floor);
        }
    }
}
