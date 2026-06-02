package com.rcb.constructor_chaining2;

public class Car {
	
	String brand;
	double price;
	String color;
	String fuel;
	
	Car(String brand,double price)
	{
		this.brand=brand;
		this.price=price;
		
	}
	Car(String brand,double price,String color)
	{
		this(brand,price);
		this.color=color;
	}
	Car(String brand,double price,String color,String fuel)
	{
		this(brand,price,color);
		this.fuel=fuel;
		
	}
	public void displayCarDetails()
	{
		System.out.println("car brand : " +this.brand);
		System.out.println("car price : " +this.price);
		System.out.println("car color : " +this.color);
		System.out.println("car fuel : " +this.fuel);
	}
	

}
