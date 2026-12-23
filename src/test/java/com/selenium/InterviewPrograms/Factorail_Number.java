package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class Factorail_Number 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter input number : ");
		int num=sc.nextInt();
		int result=1;
		for(int i=1;i<=num;i++)
		{
			result=result*i;
		}
		System.out.println("Factorial of "+num+" is = "+result);
		
		sc.close();
	}
}