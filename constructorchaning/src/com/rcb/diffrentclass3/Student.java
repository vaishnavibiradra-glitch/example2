package com.rcb.diffrentclass3;

public class Student extends Person{
	
	String id;
	int rollno;
	
	
	Student(String name,int age,char gender,String id,int rollno)
	{
		super(name,age,gender);
		this.id=id;
		this.rollno=rollno;
		
		
		
	}

}
