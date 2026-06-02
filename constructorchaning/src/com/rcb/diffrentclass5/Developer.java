package com.rcb.diffrentclass5;

public class Developer extends Employee {
	
	String role;
	String tech;
	
	Developer(String name,long number,int id,double sal,String role,String tech)
	{
		super(name,number,id,sal);
		this.role=role;
		this.tech=tech;
		
	}
	
	public void displayDeatils()
	{
		System.out.println("devloper name : " +this.name);
		System.out.println("devloper number : " +this.number);
		System.out.println("devloper id : " +this.id);
		System.out.println("devloper sal : " +this.sal);
		System.out.println("devloper role : " +this.role);
		System.out.println("devloper tech : " +this.tech);
	}

}
