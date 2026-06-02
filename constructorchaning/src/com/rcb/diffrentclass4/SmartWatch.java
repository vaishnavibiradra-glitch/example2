package com.rcb.diffrentclass4;

public class SmartWatch extends Watch {
	
	String features;
	
	SmartWatch(String brand,double price,String type,String features)
	{
		super(brand,price,type);
		this.features=features;
	}
	
	
	public void displayDetails()
	{
		System.out.println("Smartwatch brand is : " +this.brand);
		System.out.println("Smartwatch price is : " +this.price);
		System.out.println("Smartwatch type is : " +this.type);
		System.out.println("Smartwatch features is : " +this.features);

	}

}
