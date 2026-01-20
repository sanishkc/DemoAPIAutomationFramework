package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.BaseService;
import com.api.models.request.UserLoginRequest;
import com.api.models.request.UserSignupRequest;
import com.api.models.response.UserLoginResponse;
import com.api.services.AuthenticationService;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

@Listeners(com.api.listeners.TestListener.class)
public class AuthenticationTest extends BaseService{
	
	AuthenticationService authenticationService = new AuthenticationService();
	
	//@Test (description = "Verify the User Login")
	public void verifyUserLoginTest() {
		
		Response response = authenticationService.userLogin("{\"username\": \"testuser101@test.com\",\"password\": \"testuser101@test.com\"}");
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	@Test (description = "Verify the User Login with Model Request and Response")
	public void verifyUserLoginWithModelsTest() {
		
		UserLoginRequest userLoginRequest = new UserLoginRequest("testuser101@test.com", "testuser101@test.com");	
		Response response = authenticationService.userLogin(userLoginRequest);
		UserLoginResponse userLoginResponse = response.as(UserLoginResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(userLoginResponse.getEmail(), "testuser101@test.com");
		
	}
	
	//@Test (description = "Verify the User Sign Up with Builder Design Pattern")
	public void verifyUserSignupTest() {
		
		UserSignupRequest userSignupRequest = new UserSignupRequest.Builder()
		.username("testuser107@test.com")
		.password("testuser107@test.com")
		.email("testuser107@test.com")
		.firstName("testuser107@test.com")
		.lastName("testuser107@test.com")
		.mobileNumber("7081189529")
		.build();
	
		Response response = authenticationService.userSignup(userSignupRequest);
		Assert.assertEquals(response.asPrettyString(), "User registered successfully!");	
		Assert.assertEquals(response.getStatusCode(), 200);	
	}
	
	//@Test (description = "Verify the User Forgot Password")
	public void verifyUserForgotPasswordTest() {
		
	
		Response response = authenticationService.userForgotPassword("testuser109@test.com");

		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println(response.asPrettyString());
		Assert.assertTrue(response.asPrettyString().contains("If your email exists in our system"));
	}

}
