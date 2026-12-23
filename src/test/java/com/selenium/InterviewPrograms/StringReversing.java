package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class StringReversing 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your input String");
		String str=sc.nextLine();
		
		//=====================TYPE1============================
		System.out.println("Logs of Type1 logic Start");
		System.out.println("Given Input String = "+str);
		String rev1="";
		char ch1;
		for(int i=0;i<str.length();i++)
		{
			ch1=str.charAt(i);
			rev1=ch1+rev1;
		}
		System.out.println("Output of Type1 Reverse String = "+rev1);
		System.out.println("Logs of Type1 logic End");
		
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		
		
		//==================TYPE2=============================
		System.out.println("Logs of Type2 logic Start");
		System.out.println("Given Input String = "+str);
		String rev2="";
		char ch2;
		for(int i=str.length()-1;i>=0;i--)
		{
			ch2=str.charAt(i);
			rev2=rev2+ch2;
		}
		System.out.println("Output of Type2 Reverse String = "+rev2);
		System.out.println("Logs of Type2 logic End");
		
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		
		//==================TYPE3=============================
		System.out.println("Logs of Type3 logic Start");
		System.out.println("Given Input String = "+str);
		StringBuilder sbd=new StringBuilder(str);
		sbd=sbd.reverse();
		System.out.println("Output of Type3 Reverse String = "+sbd);
		System.out.println("Logs of Type3 logic End");
		
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		
		//==================TYPE4=============================
		System.out.println("Logs of Type4 logic Start");
		System.out.println("Given Input String = "+str);
		StringBuffer sbf=new StringBuffer(str);
		sbf=sbf.reverse();
		System.out.println("Output of Type4 Reverse String = "+sbf);
		System.out.println("Logs of Type4 logic End");
		
		sc.close();
	}
}