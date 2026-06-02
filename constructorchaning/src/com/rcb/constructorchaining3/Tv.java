package com.rcb.constructorchaining3;

public class Tv {
		String brand;
		double price;
		String color;
		
		
		Tv(String brand,double price)
		{
			this.brand=brand;
			this.price=price;
			
		}
		Tv(String brand,double price,String color)
		{
			this(brand,price);
			this.color=color;
		}
		
		public void displayTvDetails()
		{
			System.out.println("tv brand : " +this.brand);
			System.out.println("tv price : " +this.price);
			System.out.println("tv color : " +this.color);
		
		}
		

	}


