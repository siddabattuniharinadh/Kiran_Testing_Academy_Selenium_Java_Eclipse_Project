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
		return value;
	}
	public void teardown()
	{
		driver.quit();
	}
	public void setupBrowser(String browserValue)
	{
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
		co=new ChromeOptions();
		co.addArguments("--start-maximized","--incognito","--remote-allow-origin=*");
		driver=new ChromeDriver(co);
	}
	public void setupEdge()
	{
		eo=new EdgeOptions();
		eo.addArguments("--start-maximized","--inprivate","--remote-allow-origin=*");
		driver=new EdgeDriver(eo);
	}
	public void setupFirefox()
	{
		fo=new FirefoxOptions();
		fo.addArguments("--start-maximized","--private-window","--remote-allow-origin=*");
		driver=new FirefoxDriver(fo);
	}
	public void launchurl()
	{
		driver.get(getPropertyValue("url"));
	}
	
}