package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class ArmStrong_Number 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number :");
		int num=sc.nextInt();
		System.out.println("Given input number is = "+num);
		int res=0,rem,orignum=num;
		int digits_cnt=String.valueOf(orignum).length();
		while(orignum>0)
		{
			rem=orignum%10;
			res=res+(int) Math.pow(rem, digits_cnt);
			orignum=orignum/10;
		}
		System.out.println(res);
		if(num==res)
		{
			System.out.println("Given number "+num +" is an ArmStrong Number");
		}
		else
		{
			System.out.println("Given number "+num+" is not an ArmStrong Number");
		}
		sc.close();
	}
}