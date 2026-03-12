package com.exception;

public class InvalidLocatorType extends Error {
	private String locatorType;
	public InvalidLocatorType(String locatorType) {
		this.locatorType=locatorType;
	}
	
	@Override
	public String getMessage() {
		
		return locatorType;
	}
}
