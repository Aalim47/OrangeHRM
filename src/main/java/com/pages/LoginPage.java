package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.DriverManager;
import com.utilities.WaitFor;

public class LoginPage {

	public  LoginPage() {
		PageFactory.initElements(DriverManager.getDriver(),this);

	}
	
	@FindBy(xpath="//input[@name='username']")
	WebElement username;

	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginbtn;
	
	public void enterUsername(String usernm) {
		System.out.println("Enter username");
		
		WaitFor.elementToBeClickable(username, usernm);
	}
	
	public void enterPassword(String pwd) {
		
		System.out.println("Enter password");
		
		WaitFor.elementToBeClickable(password, pwd);
		
		
	}
	
	public void enterLogBtn() {
		
		System.out.println("Clicked on login button");
		 WaitFor.elementToBeClickable(loginbtn).click();
		

	}
}
