package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class Number_Reversing 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number :");
		int num=sc.nextInt();
		
		//=======================TYPE1========================
		System.out.println("Logs of Type1 logic Start");
		System.out.println("Given Input Number = "+num);
		int res1;
		String str1=String.valueOf(num);
		StringBuilder sbd=new StringBuilder(str1);
		sbd=sbd.reverse();
		res1=Integer.parseInt(sbd.toString());
		System.out.println("Output of Type1 Reversed Number ="+res1);
		System.out.println("Logs of Type1 logic End");
		
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		
		//=======================TYPE2========================
		System.out.println("Logs of Type2 logic Start");
		System.out.println("Given Input Number = "+num);
		int res2=0,rem;
		while(num>0)
		{
			rem=num%10;
			res2=res2*10+rem;
			num=num/10;
		}
		System.out.println("Output of Type2 Reversed Number ="+res2);
		System.out.println("Logs of Type2 logic End");
		
		
		
		
		
		
		
		sc.close();
	}
}