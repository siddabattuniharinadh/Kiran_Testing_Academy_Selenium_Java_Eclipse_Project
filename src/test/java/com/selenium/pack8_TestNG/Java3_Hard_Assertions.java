package com.selenium.pack8_TestNG;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.selenium.utils.TestBase;
public class Java3_Hard_Assertions extends TestBase
{
	@BeforeMethod
	@Parameters ("browser")
	public void beforeTest(String browser)
	{
		System.out.println("Starting test setup");
		setupBrowser(browser);
		System.out.println("Test setup completed");
	}
	
	@Test (priority=0,enabled=true,invocationCount=2)
	public void test1()
	{
		System.out.println("Starting test1");
		launchurl();
		System.out.println("test1 completed");
	}
	
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("Starting test cleanup");
		teardown();
		System.out.println("Test cleanup completed");
	}
	
}
