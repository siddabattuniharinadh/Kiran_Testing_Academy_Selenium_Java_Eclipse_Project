package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class Repetetive_or_Duplicate_Characters_in_a_String 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String :");
		String str=sc.nextLine();
		String OriginalStr=str.toLowerCase();
		for(int i=0;i<OriginalStr.length();i++)
		{
			for(int j=i+1;j<OriginalStr.length();j++)
			{
				if(OriginalStr.charAt(i)==OriginalStr.charAt(j))
				{
					System.out.println(OriginalStr.charAt(i));
					break;
				}
			}
		}
		
		sc.close();
	}
}