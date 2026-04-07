package com.keywords;

class Result
{
	String grade;
	public void setResult()
	{
		grade="A+";
	}
}
class Staff extends Result implements Student,Admin
{
	String stname ="Rahul";

	@Override
	public void show() 
	{
		System.out.println("SRNO is...."+srno);
		System.out.println("CNAme is...."+cname);
		System.out.println("Stname is...."+stname);
		
	}
}
public class InterfaceDemo 
{
	public static void main(String[] args) 
	{
		Staff s1=new Staff();
		s1.setResult();
		s1.show();
	}
}

		
	
	
	


