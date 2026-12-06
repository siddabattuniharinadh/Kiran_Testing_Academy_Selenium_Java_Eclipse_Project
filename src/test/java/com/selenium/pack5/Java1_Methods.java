package com.selenium.pack5;


public class Java1_Methods 
{
	public static void main(String[] args) 
	{
		Java1_Methods jm=new Java1_Methods();
		System.out.println(jm.subtract(3, 6));
		System.out.println(Java1_Methods.add(6, 9));
	}
	public int subtract(int a,int b)
	{
		int c=a-b;
		return c;
	}
	public static int add(int x,int y)
	{
		int z=x+y;
		return z;
	}
}

class Java2_Methods
{
	
}