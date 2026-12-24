package com.selenium.pack8_TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Java2 
{
	WebDriver driver;
	
	@BeforeTest
	public void beforetest()
	{
		System.out.println("Execution Starts");
	}
	@BeforeMethod
	public void beforemethod()
	{
		ChromeOptions co=new ChromeOptions();
		co.addArguments("--start-maximized","--incognito","--remote-allow-origins=*");
		driver=new ChromeDriver(co);
	}
	@Test (priority=1,enabled=true)
	public void amazonTest()
	{
		driver.get("https://www.amazon.com");
	}
	@Test (priority=0,enabled=true)
	public void flipkartTest()
	{
		driver.get("https://www.flipkart.com");
	}
	@AfterMethod
	public void afterMethod()
	{
		String currentTitle=driver.getTitle();
		WebDriverWait expwait=new WebDriverWait(driver,Duration.ofSeconds(20));
		expwait.until(ExpectedConditions.titleIs(currentTitle));
		System.out.println("Current Title => "+currentTitle);
		System.out.println("Current URL => "+driver.getCurrentUrl());
		System.out.println("Session ID => "+driver.getWindowHandle());
		driver.quit();
	}
	@AfterTest
	public void afterTest()
	{
		System.out.println("Execution Completed");
	}
	
}