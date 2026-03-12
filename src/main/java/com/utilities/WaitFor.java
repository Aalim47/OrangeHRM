package com.utilities;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.DriverManager;
import com.base.Keyword;

public  class WaitFor {

	private static WebDriverWait wait;
	
	static {
		
		wait = new WebDriverWait(DriverManager.getDriver(),Duration.ofSeconds(35));
		wait.pollingEvery(Duration.ofMillis(350));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		        By.cssSelector(".loader-class")));
		wait.ignoring(NoSuchElementException.class);
		wait.ignoring(ElementClickInterceptedException .class);
		
		
	}
	public static void presenceOfElement(String locator,String textToEnter) {
		
		String locatorType=locator.split("##")[0];
		String locatorValue = locator.split("##")[1];
		
		Keyword keyword = new Keyword();
		By by= keyword.getBy(locatorType, locatorValue);
        wait.until(ExpectedConditions.presenceOfElementLocated(by)).sendKeys(textToEnter);
	}
	
public static void presenceOfElement(String locator) {
		
		String locatorType=locator.split("##")[0];
		String locatorValue = locator.split("##")[1];
		
		Keyword keyword = new Keyword();
		By by =keyword.getBy(locatorType, locatorValue);
		wait.until(ExpectedConditions.presenceOfElementLocated(by)).click();
	}

  public static void elementToBeClickable(WebElement el, String textToEnter) {
	
	  wait.until(ExpectedConditions.elementToBeClickable(el)).sendKeys(textToEnter);;

}
  
  public static WebElement elementToBeClickable(WebElement el) {
 WebElement element = wait.until(ExpectedConditions.elementToBeClickable(el));
 return element;
}
  
  

}
