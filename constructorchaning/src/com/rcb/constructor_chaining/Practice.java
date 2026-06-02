package com.rcb.constructor_chaining;

public class Practice {
     int a=10;
public   void test()
{
	int a=20;
	System.out.println(this.a);

}
public static void main(String[] args)
{     Practice p=new Practice();
	   p. test();
}
}
