package com.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropHander {
	String filePath;
	 PropHander(String filePath) {
		this.filePath=filePath;

	}
	
	public String get(String key, String filePath) {
		FileInputStream fis = null;
		String value = null;
		try {
			fis = new FileInputStream(filePath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		Properties prop = new Properties();
		try {
			prop.load(fis);
			value = prop.getProperty(key);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return value;
	}

	public String get(String key) {
	String baseDir =	System.getProperty("user.dir");
		return get(key,baseDir+filePath);

	}
	
}
