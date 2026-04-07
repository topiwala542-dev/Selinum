package com.practicels;

import java.util.Scanner;

public class CountExample 
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int letters = 0, digits = 0, words = 0;

        // Count letters and digits
        for (int i = 0; i < str.length(); i++) 
        {
            char ch = str.charAt(i);

            if (Character.isLetter(ch)) 
            {
                letters++;
            } 
            else if (Character.isDigit(ch)) 
            {
                digits++;
            }
        }

        // Count words
        String[] w = str.trim().split("\\s+");
        if (str.trim().length() != 0) 
        {
            words = w.length;
        }

        // Output
        System.out.println("Letters: " + letters);
        System.out.println("Digits: " + digits);
        System.out.println("Words: " + words);
    }
}
