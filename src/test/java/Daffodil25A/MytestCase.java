package Daffodil25A;

import java.io.IOException;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import com.base.DriverManager;
import com.base.Hooks;
import com.pages.Dashbord;
import com.pages.LoginPage;
import com.utilities.App;
import com.utilities.WaitFor;

import static com.utilities.WaitFor.*;
import static com.Locator.Locator.*;



public class MytestCase {


	WebDriverWait  waitfor;
	com.base.Keyword keywd = new com.base.Keyword();

  
	
   @Ignore
   @Test
	public void clickOnPIM() throws InterruptedException, IOException {
	
		WaitFor.presenceOfElement(PIM);
		WaitFor.presenceOfElement(addbtn);
		WaitFor.presenceOfElement(firstName, "aalim");
		WaitFor.presenceOfElement(lastName, "nadaf");
		WaitFor.presenceOfElement(saveBtn);

		WaitFor.presenceOfElement(adminMenu);

		WaitFor.presenceOfElement(adminAddBtn);

		WaitFor.presenceOfElement(EmpName, "aalim");
		
	}

	@Test
	public void clickOnPIMUsingPOM() throws InterruptedException {
        
		
		
		Dashbord dash = new Dashbord();
		dash.clickonViewPIMMenu();
		dash.clickOnAddBtn();
		dash.enterFirstName("divya");
		dash.enterLastName("nadaf");
	
		dash.clicOnSaveBtn();

		dash.clickOnAdminMenu();
		dash.clickOnAddBtn();

		dash.enterEmpName("nadaf");
		dash.validEmpName();

	
		
	}
	
}
