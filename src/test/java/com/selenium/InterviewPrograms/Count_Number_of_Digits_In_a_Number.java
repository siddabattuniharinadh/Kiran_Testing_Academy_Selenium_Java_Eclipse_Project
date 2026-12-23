package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class Count_Number_of_Digits_In_a_Number 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Input Number :");
		int num=sc.nextInt();
		System.out.println("Given Input Number = "+num);
		
		//===========Type1==================
		int digit_count=0,originalnum=num;
		while(originalnum!=0)
		{
			originalnum=originalnum/10;
			digit_count=digit_count+1;
		}
		System.out.println("Total number of Digits in "+num +" are = "+digit_count);
		
		
		
		//==========Type2=====================
		int dig_cnt=String.valueOf(num).length();
		System.out.println("Total number of Digits in "+num +" are = "+dig_cnt);
		
		
		
		
		
		sc.close();
	}
}