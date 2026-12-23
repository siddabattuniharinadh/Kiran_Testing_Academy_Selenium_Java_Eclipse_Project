package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class Palindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Number or String ??");
		String ip=sc.nextLine();
		if(ip.equalsIgnoreCase("Number"))
		{
			int num=sc.nextInt();
			System.out.println("Given Number is ="+num);
			int Originalnum=num;
			String str=String.valueOf(Originalnum);
			StringBuilder sbd=new StringBuilder(str);
			sbd=sbd.reverse();
			int Reversenum=Integer.parseInt(sbd.toString());
			if(Originalnum==Reversenum)
			{
				System.out.println("Given number "+num+" is a palindrome");
			}
			else
			{
				System.out.println("Given number "+num+" is not a palindrome");
			}
		}
		if(ip.equalsIgnoreCase("String"))
		{
			String str=sc.nextLine();
			System.out.println("Given String is ="+str);
			String Originalstr=str,Reversestr;
			StringBuilder sbd=new StringBuilder(Originalstr);
			sbd=sbd.reverse();
			Reversestr=sbd.toString();
			if(Originalstr.equalsIgnoreCase(Reversestr))
			{
				System.out.println("Given String "+str+" is a palindrome");
			}
			else
			{
				System.out.println("Given String "+str+" is not a palindrome");
			}
		}
		
		sc.close();
	}
}