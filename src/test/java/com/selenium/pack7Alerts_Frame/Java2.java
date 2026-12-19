package com.selenium.pack7Alerts_Frame;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class Java2 
{
	public static void main(String[] args) throws Exception 
	{
		ChromeOptions co=new ChromeOptions();
		co.addArguments("--start-maximized","--incognito","--remote-allow-origins=*");
		WebDriver driver=new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		//driver.switchTo().frame(driver.findElement(By.xpath("//form[@method='get']")));
		driver.findElement(By.xpath("//input[@id='my-text-id']")).sendKeys("Harinadh");
		
		Thread.sleep(5*1000);
		driver.quit();
	}
}