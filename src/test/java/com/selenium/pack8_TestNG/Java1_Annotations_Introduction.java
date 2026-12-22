package com.selenium.pack8_TestNG;

import java.lang.reflect.Method;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Java1_Annotations_Introduction 
{
	
	@Test (priority=0,enabled=true)
	public static void login()
	{
		System.out.println("Executing Login Script");
	}
	
	@Test (priority=1,enabled=true)
	public static void inbox()
	{
		System.out.println("Executing Inbox Script");
	}
	
	@Test (priority=2,enabled=false)
	public static void composeEmail()
	{
		System.out.println("Executing Compose Email Script");
	}
	
	/*
	@BeforeTest
	public void openBrowser()
	{
		System.out.println("Executing Browser Launch Script");
	}
	
	@BeforeMethod
	public void beforeMethod(Method method)
	{
		//System.out.println("================================");
	    System.out.println("*****   Executing Before Method: " + method.getName() +"   *****");
	    //System.out.println("================================");
	}
	
	@AfterMethod
	public void afterMethod(Method method)
	{
		System.out.println("*****   Executing After Method: " + method.getName() +"   *****");
	}
	*/
	
}