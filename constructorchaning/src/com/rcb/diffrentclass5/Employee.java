package com.rcb.diffrentclass5;

public class Employee extends Person {
	
	int id;
	double sal;
	 
	Employee(String name,long number,int id,double sal)
	{
		super(name,number);
		this.id=id;
		this.sal=sal;
	}

}
