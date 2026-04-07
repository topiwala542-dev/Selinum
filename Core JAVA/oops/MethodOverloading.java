package com.oops;

class Addition
{
	int x,y;
	public void sum()
	{
		x = 10;
		y = 20;
		System.out.println("First sum is...."+(x+y));
	}
	public void sum(int a)
	{
		x=a=2;
		System.out.println("Second sum is...."+(a+y));
	}
	public void sum(float a)
	{
		x=y=a;
		System.out.println();
	}
}

public class MethodOverloading 
{
	public static void main(String[] args) 
	{
		Addition s1=new Addition();
		s1.sum();
		s1.sum();
	}

}
