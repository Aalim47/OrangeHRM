package com.Locator;

public interface Locator {

	String UserName = "xpath##//input[@name='username']";
	String password = "xpath##//input[@placeholder='Password']";
	String loginbtn = "xpath##//button[@type='submit']";
	String dashbord = "xpath##//h6[text()='Dashboard']";
	String PIM = "xpath##//a[@href='/web/index.php/pim/viewPimModule']";
	String addbtn = "xpath##//button[@class='oxd-button oxd-button--medium oxd-button--secondary']";
	String firstName="xpath##//input[@placeholder='First Name']";
	String lastName="xpath##//input[@placeholder='Last Name']";
	String saveBtn = "xpath##//button[text()=' Save ']";
	String adminMenu="xpath##//a[@href='/web/index.php/admin/viewAdminModule']";
	String adminAddBtn="xpath##//button[text()=' Add ']";
	String EmpName="xpath##//input[@placeholder=\"Type for hints...\"]";
	String SearchEmpName="xpath##//div[@class='oxd-autocomplete-wrapper']/div[2]//div//span";

}
