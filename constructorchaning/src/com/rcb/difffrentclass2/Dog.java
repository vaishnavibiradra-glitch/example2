package com.rcb.difffrentclass2;

public class Dog extends Animal {
	
       int  nails;
       String uses;
       
      Dog(String animalName,double price,int nails,String uses)
      {
    	  super(animalName,price);
    	  this.nails=nails;
    	  this.uses=uses;
      }
	

}
