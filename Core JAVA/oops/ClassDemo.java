package com.oops;

class Student
{
	int rno;
	String name,city;
	public void assignvalue()
	{
		rno =1;
		name ="Deep";
		city = "Bilimora";		
	}
	public void display()
	{
		System.out.println("Rno is ..." + rno);
		System.out.println("Name is ..." + name);
		System.out.println("City is ..." + city);
	}
}
	public class ClassDemo
{
	public static void main (String[] args)
	{
	
	Student s1=new Student();
	s1.display();
	//s1.assignvalue();
	//s1.display();
	
}
	}
