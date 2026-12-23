package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class Prime_or_Composite 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Input Number : ");
		int num=sc.nextInt();
		boolean isprime = true;
		for(int i=2;i<=num/2;i++)
		{
			if(num%i==0)
			{
				System.out.println(num+" is a Composite Number.");
				isprime=false;
				break;
			}
		}
		if(isprime)
		{
			System.out.println(num +" is a Prime Number.");
		}
		sc.close();
	}
}