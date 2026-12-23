package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class Sum_of_Digits_in_a_given_Number 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number :");
		int num=sc.nextInt();
		int sum=0,Originalnum=num,rem;
		
		while(Originalnum!=0)
		{
			rem=Originalnum%10;
			sum=sum+rem;
			Originalnum=Originalnum/10;
		}
		System.out.println("The sum of Digits of "+num+" is = "+sum);
		sc.close();
	}
}