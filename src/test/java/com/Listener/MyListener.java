package com.Listener;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.base.DriverManager;

public class MyListener implements ITestListener {
	@Override
	public void onTestFailure(ITestResult result) {
		
		 RemoteWebDriver driver =DriverManager.getDriver();
		 
		File img = driver.getScreenshotAs(OutputType.FILE);
		
		 try {
			FileUtils.copyFile(img,new File("OnFailScreenShot.jpg"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
