package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class Even_or_Odd 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Input Number : ");
		int num=sc.nextInt();
		if(num%2==0)
		{
			System.out.println(num+" is even number");
		}
		else
		{
			System.out.println(num+" is odd number");
		}
		sc.close();
	}
}