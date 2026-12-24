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
		setupBrowser(browser);
	}
	
	@Test
	public void test1()
	{
		launchurl();
	}
	
	@AfterMethod
	public void afterMethod()
	{
		teardown();
	}
	
}