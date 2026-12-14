package com.selenium.pack6_DropDowns;
import java.time.Duration;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Class1 
{
	private static final Logger LOGGER = Logger.getLogger(Class1.class.getName());
	private static final Duration WAIT_TIMEOUT = Duration.ofSeconds(20);
	public static void main(String[] args) throws Exception 
	{
		WebDriver driver = null;
		try 
		{
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--start-maximized", "--incognito", "--remote-allow-origins=*");
			LOGGER.info("Launching Chrome browser.");
			driver = new ChromeDriver(options);
			LOGGER.info("Chrome browser launched successfully.");
			driver.manage().timeouts().implicitlyWait(Duration.ZERO);
			WebDriverWait wait = new WebDriverWait(driver, WAIT_TIMEOUT);
			LOGGER.info("Opening Facebook webpage.");
			driver.get("https://www.facebook.com");
			LOGGER.info("Facebook webpage opened.");
			clickElement(wait, By.xpath("//span[text()='Create new account']"), "Create new account");
			LOGGER.info("Waiting for the signup form name section to become visible.");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Name']")));
			LOGGER.info("Signup form name section is visible.");
			enterText(wait, By.xpath("//input[@autocomplete='given-name']"), "first name", "Hari");
			enterText(wait, By.xpath("//input[@autocomplete='family-name']"), "last name", "Sidd");
			clickElement(wait, By.xpath("//div[@aria-label='Select day']"), "Date of birth day dropdown");
			clickElement(wait, By.xpath("//div[text()='10']"), "day 10");
			clickElement(wait, By.xpath("//div[@aria-label='Select month']"), "Date of birth month dropdown");
			clickElement(wait, By.xpath("//div[text()='August']"), "month August");
			clickElement(wait, By.xpath("//div[@aria-label='Select year']"), "Date of birth year dropdown");
			clickElement(wait, By.xpath("//div[text()='1997']"), "year 1997");
			clickElement(wait, By.xpath("//div[@aria-label='Gender']"), "Gender dropdown");
			clickElement(wait, By.xpath("//div[text()='Male']"), "gender Male");
			enterText(wait, By.xpath("//input[@aria-label='Mobile number or email address']"),"mobile number or email address", "8899009988");
			enterText(wait, By.xpath("//input[@aria-label='Password']"), "password", "1234@#$%");
			clickElement(wait, By.xpath("(//div[@role='button'])[5]"), "Sign up");
		} 
		catch (NoSuchSessionException exception)
		{
			LOGGER.severe("The WebDriver session is no longer available: " + exception.getMessage());
			throw exception;
		}
		finally 
		{
			if (driver != null) 
			{
				LOGGER.info("Closing Chrome browser.");
				driver.quit();
				LOGGER.info("Chrome browser closed.");
			}
		}
	}
	private static void clickElement(WebDriverWait wait, By locator, String elementName) 
	{
		try
		{
			LOGGER.info("Waiting for " + elementName + " to be clickable.");
			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
			LOGGER.info("Clicking " + elementName + ".");
			element.click();
			LOGGER.info("Clicked " + elementName + ".");
		}
		catch (NoSuchElementException exception)
		{
			LOGGER.severe("Could not find " + elementName + ": " + exception.getMessage());
			throw exception;
		}
		catch (TimeoutException exception)
		{
			LOGGER.severe("Timed out waiting for " + elementName + " to become clickable: " + exception.getMessage());
			throw exception;
		}
		catch (ElementClickInterceptedException exception)
		{
			LOGGER.severe("Another element blocked the click on " + elementName + ": " + exception.getMessage());
			throw exception;
		}
	}
	private static void enterText(WebDriverWait wait, By locator, String fieldName, String value) 
	{
		try
		{
			LOGGER.info("Waiting for the " + fieldName + " field to be ready.");
			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
			LOGGER.info("Entering value into the " + fieldName + " field.");
			element.sendKeys(value);
			LOGGER.info("Value entered into the " + fieldName + " field.");
		}
		catch (NoSuchElementException exception)
		{
			LOGGER.severe("Could not find the " + fieldName + " field: " + exception.getMessage());
			throw exception;
		}
		catch (TimeoutException exception)
		{
			LOGGER.severe("Timed out waiting for the " + fieldName + " field: " + exception.getMessage());
			throw exception;
		}
	}
}