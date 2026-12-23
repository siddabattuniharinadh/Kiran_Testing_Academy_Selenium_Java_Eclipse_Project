package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class Swap_Numbers 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number : ");
		int num1=sc.nextInt();
		System.out.println("Enter 2nd number : ");
		int num2=sc.nextInt();
		
		//============TYPE1===========================
		System.out.println("Logs of Type1 logic Start");
		System.out.println("Given Input numbers are :  num1="+num1+"   num2="+num2);
		int temp=num2;
		num2=num1;
		num1=temp;
		System.out.println("Output of Type1 Swap Numbers are  num1="+num1+"    num2="+num2);
		System.out.println("Logs of Type1 logic End");
		
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		
		//===============TYPE2=======================
		System.out.println("Logs of Type2 logic Start");
		System.out.println("Given Input numbers are :  num1="+num1+"   num2="+num2);
		num1=num1+num2;
		num2=num1-num2;
		num1=num1-num2;
		System.out.println("Output of Type2 Swap Numbers are  num1="+num1+"    num2="+num2);
		System.out.println("Logs of Type2 logic End");
		
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		
		//=========================TYPE3=================================
		System.out.println("Logs of Type3 logic Start");
		System.out.println("Given Input numbers are :  num1="+num1+"   num2="+num2);
		num1=num1^num2;
		num2=num1^num2;
		num1=num1^num2;
		System.out.println("Output of Type3 Swap Numbers are  num1="+num1+"    num2="+num2);
		System.out.println("Logs of Type3 logic End");
	}
}