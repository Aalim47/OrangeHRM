package com.pages;

import static com.Locator.Locator.saveBtn;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertListContains;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Locator.Locator;
import com.base.DriverManager;
import com.utilities.WaitFor;

public class Dashbord {

	public Dashbord() {
		PageFactory.initElements(DriverManager.getDriver(), this);
	}

	@FindBy(css = "a[href$='PimModule']")
	WebElement viewPIMMenu;

	@FindBy(css = "button[class$='secondary']")
	WebElement addbtn;

	@FindBy(css = "input[name$='firstName']")
	WebElement firstName;

	@FindBy(css = "input[placeholder$='Last Name']")
	WebElement lastName;

	@FindBy(css = "button[class$='space']")
	WebElement saveBtn;

	@FindBy(css = "a[href$='viewAdminModule']")
	WebElement adminMenu;

	@FindBy(css = "button[class$='secondary']")
	WebElement adminAddBtn;

	@FindBy(css = "input[placeholder$='for hints...']")
	WebElement EmpName;
	
	@FindBy(xpath = "//div[@class='oxd-autocomplete-wrapper']/div[2]//div//span")
    WebElement VerifyEmp;
	
	public void clickonViewPIMMenu() {

	 WaitFor.elementToBeClickable(viewPIMMenu).click();;
	

	}

	public void clickOnAddBtn() {
	WaitFor.elementToBeClickable(addbtn).click();;
	
	}

	public void enterFirstName(String firstnm) {

		WaitFor.elementToBeClickable(firstName, firstnm);
		// firstName.sendKeys(firstnm);
	}

	public void enterLastName(String lastnm) {

		WaitFor.elementToBeClickable(lastName, lastnm);
		// lastName.sendKeys(lastnm);
	}

	public void clicOnSaveBtn() throws InterruptedException {
		Thread.sleep(6000);
		WaitFor.elementToBeClickable(saveBtn).click();;
		
	}

	public void clickOnAdminMenu() {

		 WaitFor.elementToBeClickable(adminMenu).click();;

	}

	public void enterEmpName(String empNm) {

		WaitFor.elementToBeClickable(EmpName, empNm);
//		EmpName.sendKeys(empNm);

	}
	
	
	public void validEmpName() {
   String empName =  WaitFor.elementToBeClickable(VerifyEmp).getText();
	
	assertEquals("divya nadaf", empName);

	}
}
