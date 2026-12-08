package com.selenium.pack5;


public class Java1_Methods 
{
	public static void main(String[] args) 
	{
		Java1_Methods jm=new Java1_Methods();
		System.out.println(jm.subtract(3, 6));
		System.out.println(Java1_Methods.add(6, 9));
		jm.Method1("Harinadh","Siddabattuni");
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
	public void Method1(String a,String b)
	{
		System.out.println(a);
		System.out.println(b);
	}
}

class Java2_Methods
{
	
}