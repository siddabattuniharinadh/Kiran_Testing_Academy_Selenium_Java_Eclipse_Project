package com.selenium.pack8_TestNG;

import java.lang.reflect.Method;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Java1_Annotations_Introduction 
{
	
	@Test
	public static void login()
	{
		System.out.println("Executing Login Script");
	}
	
	@Test
	public static void inbox()
	{
		System.out.println("Executing Inbox Script");
	}
	
	@BeforeMethod
	public void beforeMethod(Method method)
	{
		//System.out.println("================================");
	    System.out.println("*****   Executing Test: " + method.getName() +"   *****");
	    //System.out.println("================================");
	}

}