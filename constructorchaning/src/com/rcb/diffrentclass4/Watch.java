package com.rcb.diffrentclass4;

public class Watch extends Electronics {
	
	String type;
	
	Watch(String brand,double price,String type)
	{
		super(brand,price);
		this.type=type;
	}

}
