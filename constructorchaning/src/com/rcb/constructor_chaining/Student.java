package com.rcb.constructor_chaining;

public class Student {
	
	String name;
    int id;
    double marks;
    long number;
   
   Student(int id,String name)
   {
	   this.id=id;
	   this.name=name;
	   
	   
   }
   Student(int id,String name,double marks)
   {
	   this(id,name);
	   this.marks=marks;
   }
   Student(int id,String name,double marks,long number)
   {
	   this(id,name,marks);
	   this.number=number;
	   
   }
   
   public void displayStudentDetails()
   {
	   System.out.println("student id "+this.id);
	   System.out.println("student name "+this.name);
	   System.out.println("student marks "+this.marks);
	   System.out.println("student number "+this.number);
	  
   }

}
