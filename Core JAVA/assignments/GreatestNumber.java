package com.assignments;

import java.util.Scanner;

public class GreatestNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First No :- ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter Second No :- ");
		int num2 = sc.nextInt();
		
		System.out.println("Enter Third No :- ");
		int num3 = sc.nextInt();
		
		if (num1>num2 && num1>num3)
		{
			System.out.println("Greatest Number is:- "+ num1);
			String num4 = sc.nextLine();
		}
		
		else if (num2>num3)
		{
		
			System.out.println("Greatest Number is:- "+num2);
			String num4 = sc.nextLine();
		}
		else
		{
			System.out.println("Greatest Number is:- "+num3);
			String num4 = sc.nextLine();
		}

	}
}
