package com.selenium.utils;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;


public class TestBase 
{
	WebDriver driver;
	FileReader fr;
	Properties prop;
	ChromeOptions co;
	EdgeOptions eo;
	FirefoxOptions fo;
	

	public String getPropertyValue(String str)
	{
		System.out.println("Loading property: " + str);
		try 
		{
			fr=new FileReader("./src/test/resources/config.properties");
		} 
		catch(FileNotFoundException e) 
		{
			e.printStackTrace();
		}
		prop=new Properties();
		try 
		{
			prop.load(fr);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		String value=prop.getProperty(str);
		System.out.println("Property loaded: " + str);
		return value;
	}
	public void teardown()
	{
		System.out.println("Closing browser");
		driver.quit();
		System.out.println("Browser closed");
	}
	public void setupBrowser(String browserValue)
	{
		System.out.println("Setting up browser: " + browserValue);
		if(browserValue.equalsIgnoreCase("chrome"))
		{
			setupChrome();
		}
		else if(browserValue.equalsIgnoreCase("edge"))
		{
			setupEdge();
		}
		else if(browserValue.equalsIgnoreCase("firefox"))
		{
			setupFirefox();
		}
		else
		{
			throw new IllegalArgumentException("Invalid browser: " + browserValue);
		}		
	}
	public void setupChrome()
	{
		System.out.println("Launching Chrome browser");
		co=new ChromeOptions();
		co.addArguments("--start-maximized","--incognito","--remote-allow-origin=*");
		driver=new ChromeDriver(co);
		System.out.println("Chrome browser launched");
	}
	public void setupEdge()
	{
		System.out.println("Launching Edge browser");
		eo=new EdgeOptions();
		eo.addArguments("--start-maximized","--inprivate","--remote-allow-origin=*");
		driver=new EdgeDriver(eo);
		System.out.println("Edge browser launched");
	}
	public void setupFirefox()
	{
		System.out.println("Launching Firefox browser");
		fo=new FirefoxOptions();
		fo.addArguments("--start-maximized","--private-window","--remote-allow-origin=*");
		driver=new FirefoxDriver(fo);
		System.out.println("Firefox browser launched");
	}
	public void launchurl()
	{
		System.out.println("Opening URL");
		driver.get(getPropertyValue("url"));
		System.out.println("URL opened");
	}
	
}
