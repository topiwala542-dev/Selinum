package com.assignments;

import java.util.Scanner;

public class FactorialNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Factorial Number ");
		int a = sc.nextInt();
		int fact = 1;
		int i=1;
		while(i<=a)
		{
			fact = fact*i;
			i++;
		}
		System.out.println("Factorial = "+fact);
	}

}
