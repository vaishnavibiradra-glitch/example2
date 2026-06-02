package com.rcb.constructor_chaining;

public class Employee {
	
	Employee()
	{
		this("tom");
		System.out.println("constructor-1");
	}
	Employee(int id)
	{
		this("tom");
		System.out.println("constroctor-2");
	
	}
	Employee(String name)
	{
		
		System.out.println("constrctor-3");
	}

}
