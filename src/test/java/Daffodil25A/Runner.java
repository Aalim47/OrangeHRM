package Daffodil25A;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//feature kaha hai
//stepdefinition kaha hai
@CucumberOptions(features = "src\\test\\resources",
glue = "com", plugin = 
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
  dryRun = false, tags = "not @smoke"
)
public class Runner extends AbstractTestNGCucumberTests {

	@DataProvider(parallel = false)
	@Override
	public Object[][] scenarios() {
		return super.scenarios();
		
		//1:27 videohttps://github.com/Aalim47/OrangeHRM.git
	}
	
}
