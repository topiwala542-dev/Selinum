package com.oops;

import java.util.Scanner;

public class ArrayDemo1
{
	public static void main(String[] args) 
	{
		int[] a=new int[5];
//		for (int i=1;i<5;i++)
//		{	
//		a[i]=i+0;
//		System.out.println(a[i]);
//		}
			Scanner sc=new Scanner(System.in);
			for (int i=1;i<5;i++)
		{
			System.out.println("Enter the value :");
			a[i]=sc.nextInt();
		}
			for (int i=1;i<5;i++)
			{
				System.out.print(a[i]);
			}
		

	}
}

