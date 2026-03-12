package com.utilities;

public class App {
	
	public static PropHander prop = new PropHander("/src/main/resources/application.properties");

	private App() {

	}

	public static String getBrowserName() {

		PropHander prop = new PropHander("/src/main/resources/application.properties");
		String browserName = prop.get("browser_name");
		return browserName;
		
	}

	public static String  getAppUrl(String env) {
		
		
		return prop.get(env+"_app_url");

	}

	public static String getUserName(String env) {
		return prop.get(env+"_username");
		
	}

	public static String getPassword(String env) {
		return prop.get(env+"_password");
		 
	}
	
}
