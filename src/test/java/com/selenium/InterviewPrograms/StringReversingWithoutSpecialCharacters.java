package com.selenium.InterviewPrograms;

import java.util.Scanner;

public class StringReversingWithoutSpecialCharacters 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Input String");
		String str=sc.nextLine();
		
		//=======================TYPE1========================
		System.out.println("Logs of Type1 logic Start");
		System.out.println("Given Input String = "+str);
		String rev1="";
		char ch1;
		for(int i=0;i<str.length();i++)
		{
			ch1=str.charAt(i);
			if((ch1>='A' && ch1<='Z')|(ch1>='a' && ch1<='z')|(ch1==' '))
			{
				rev1=ch1+rev1;
			}
		}
		System.out.println("Output of Type1 Reverse String = "+rev1);
		System.out.println("Logs of Type1 logic End");
		
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		
		//======================TYPE2=========================
		System.out.println("Logs of Type2 logic Start");
		System.out.println("Given Input String = "+str);
		String rev2="";
		char ch2;
		for(int i=0;i<str.length();i++)
		{
			ch2=str.charAt(i);
			if((Character.isLetter(ch2))|(ch2==' '))
			{
				rev2=ch2+rev2;
			}
		}
		System.out.println("Output of Type2 Reverse String = "+rev2);
		System.out.println("Logs of Type2 logic End");
		sc.close();
	}
}