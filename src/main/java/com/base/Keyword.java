package com.base;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.exception.InvalidBrowserName;
import com.exception.InvalidLocatorType;

public class Keyword {
	private static RemoteWebDriver driver;
	public void openBrowser(String browserName) {
		if(browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}else if(browserName.equalsIgnoreCase("fireFox")) {
			driver = new ChromeDriver();
		}else if(browserName.equalsIgnoreCase("edge")) {
			driver = new ChromeDriver();
		}else {
			throw new InvalidBrowserName(browserName);
		}
		
		DriverManager.setDriver(driver);
	}
	
	public By getBy(String locatorType,String locatorvalue){
		By element;
		if(locatorType.equalsIgnoreCase("id")) {
			element=By.id(locatorvalue);
		}else if(locatorType.equalsIgnoreCase("name")) {
			element=By.name(locatorvalue);
		}else if(locatorType.equalsIgnoreCase("className")) {
			element=By.className(locatorvalue);
		}else if(locatorType.equalsIgnoreCase("tagName")) {
			element=By.tagName(locatorvalue);
		}else if(locatorType.equalsIgnoreCase("linkText")) {
			element=By.linkText(locatorvalue);
		}else if(locatorType.equalsIgnoreCase("partialLinkText")) {
			element=By.partialLinkText(locatorvalue);
		}else if(locatorType.equalsIgnoreCase("xpath")) {
			element=By.xpath(locatorvalue);
		}else if(locatorType.equalsIgnoreCase("cssSelector")) {
			element=By.cssSelector(locatorvalue);
		}else {
			throw new InvalidLocatorType(locatorType);
		}
		return element;
	}
	
	 public void getWebElement(String locatorType,String locatorvalue) {
		driver.findElement(getBy(locatorType, locatorvalue));
	}
	 
	 public void enterText(String locator,String TextToEnter) {
		 String locatorType=locator.split("##")[0];
		 String locatorValue = locator.split("##")[1];
		getWebElement(locatorType, locatorValue);
	}

	 public  void launchUrl(String appUrl) {
		
		 driver.get(appUrl);
		
	 }
}
