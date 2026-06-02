package com.rcb.diffrrentclass;

public class Car extends Vehical {
	
	int module;
	double price;
	
	Car(String brand,int millege,int module,double price)
	{
		super(brand,millege);
		this.module=module;
		this.price=price;
		
	}

}
