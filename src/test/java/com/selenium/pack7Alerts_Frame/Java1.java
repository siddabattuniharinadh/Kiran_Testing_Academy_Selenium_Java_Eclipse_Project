package com.selenium.pack7Alerts_Frame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Java1 
{
	public static void main(String[] args) throws Exception 
	{
		ChromeOptions co=new ChromeOptions();
		co.addArguments("--start-maximized","--incognito","--remote-allow-origins=*");
		WebDriver driver=new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://store.tutorialspoint.com/selenium/practice/alerts.php");
		WebElement alertbtn=driver.findElement(By.xpath("//button[@onclick='showAlert()']"));
		untilexplicitwait(alertbtn,driver);
		alertbtn.click();
		driver.switchTo().alert().accept();
		
		Thread.sleep(5*1000);
		driver.quit();
		System.out.println("Code Executed Successfully");
	}
	public static void untilexplicitwait(WebElement ele,WebDriver dr)
	{
		WebDriverWait w=new WebDriverWait(dr,Duration.ofSeconds(20));
		w.until(ExpectedConditions.elementToBeClickable(ele));
	}
	
}