package com.rcb.constructor_chaining;

public class Mobile {
	
	String brand;
	String color;
	double price;
	int ram;
	int storage;
	
	
	Mobile(String brand,Double price)
	{
		this.brand=brand;
		this.price=price;
		
	}
	Mobile(String brand,Double price,String color)
	{
		this(brand,price);
		this.color=color;	
	}
	Mobile(String brand,Double price,String color,int ram)
	{
		this(brand,price,color);
		this.ram=ram;
	}
	Mobile(String brand,Double price,String color,int ram,int storage)
	{
		this(brand,price,color,ram);
		this.storage=storage;
	}
	
	public void displayMobileDetails()
	{
		System.out.println("mobile brand :" + this.brand);
		System.out.println("mobile price : " +this.price);
		System.out.println("mobile color : " +this.color);
		System.out.println("mobile ram : " +this.ram);
		System.out.println("mobile storage : " +this.storage);
		
	}


	
	

}
