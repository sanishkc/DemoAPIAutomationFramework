package com.api.base;

import org.testng.annotations.BeforeClass;

import com.api.filters.LoggingFilter;

import io.restassured.RestAssured;

public class BaseService {
	
	@BeforeClass
	public void setUp() {
		
		RestAssured.baseURI = "http://64.227.160.186:8080";
		
		RestAssured.filters(new LoggingFilter());
	}

}
