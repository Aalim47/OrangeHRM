package com.exception;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class InvalidBrowserName extends Error{
private String browserName;

public InvalidBrowserName(String browserName) {
	this.browserName=browserName;
}
public String getMessage() {
	return browserName;
}
}
