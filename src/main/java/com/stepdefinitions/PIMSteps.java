package com.stepdefinitions;

import com.base.Keyword;
import com.pages.Dashbord;
import com.utilities.App;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PIMSteps {

	/*
	@Given("Browser is launched and url is opended")
	public static void openBrowserAndLauncheUrl() {
		Keyword keywd = new Keyword();
		keywd.openBrowser(App.getBrowserName());
		keywd.launchUrl(App.getAppUrl("qa"));

	}*/

	@When("user opens PIM Menu")
	public void openPIMMenu() {
		Dashbord dash = new Dashbord();
		dash.clickonViewPIMMenu();
		dash.clickOnAddBtn();
	}
	@And("adds user with name Divya nadaf")
	public void addUser() {
		Dashbord dash = new Dashbord();
		dash.enterFirstName("divya");
		dash.enterLastName("nadaf");

	}
	
	@And("save the details")
	public void saveTheDetails() throws InterruptedException {
		Dashbord dash = new Dashbord();
		dash.clicOnSaveBtn();

	}
	
	@Then("verify if the user is created with same name in Admin menu")
	public void verifyIfUserIsCreated() {
		Dashbord dash = new Dashbord();
		dash.clickOnAdminMenu();
		dash.enterEmpName("nadaf");
		dash.validEmpName();
	}
	
}
