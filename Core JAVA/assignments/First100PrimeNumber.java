package com.assignments;
public class First100PrimeNumber 
{
	public static void main(String[] args) 
	{
		int num = 2;
		int count = 0;
		while(count<100) 
		{
			boolean isPrime = true;
			
			int i = 2;
			while(i<num) {
			if(num % i== 0) 
			{
				isPrime = false;
				break;
				}	
			i++;
			}
			if(isPrime)
			{
				System.out.println(num);
				count++;
			}
			num++;
		}
	}
}
