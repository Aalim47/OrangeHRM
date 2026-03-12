package com.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.constants.OfEnv;
import com.pages.LoginPage;
import com.utilities.App;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	
	
	
	@Before
	public void enterValidCredential() throws InterruptedException {

		com.base.Keyword keywd = new com.base.Keyword();

		keywd.openBrowser(App.getBrowserName());

		String env = System.getProperty("Env");
		LoginPage login = new LoginPage();
		if (env.equalsIgnoreCase("qa")) {
			DriverManager.getDriver().get(App.getAppUrl(OfEnv.QA));

			login.enterUsername(App.getUserName(OfEnv.QA));
			login.enterPassword(App.getPassword(OfEnv.QA));

		} else if (env.equalsIgnoreCase("dev")) {
			DriverManager.getDriver().get(App.getAppUrl(OfEnv.DEV));
			login.enterUsername(App.getUserName(OfEnv.DEV));
			login.enterPassword(App.getPassword(OfEnv.DEV));

		} else if (env.equalsIgnoreCase("stage")) {
			DriverManager.getDriver().get(App.getAppUrl(OfEnv.STAGE));
			login.enterUsername(App.getUserName(OfEnv.STAGE));
			login.enterPassword(App.getPassword(OfEnv.STAGE));

		} else {

		}
		login.enterLogBtn();
	}

	//@After
	public void tearDown() {
		System.out.println("Browser is closed");
		DriverManager.getDriver().quit();

	}
}
