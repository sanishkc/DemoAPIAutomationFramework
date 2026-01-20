package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.BaseService;
import com.api.models.request.UserLoginRequest;
import com.api.models.request.UserProfileRequest;
import com.api.models.response.UserProfileResponse;
import com.api.models.response.UserLoginResponse;
import com.api.services.AuthenticationService;
import com.api.services.UserManagementService;

import io.restassured.response.Response;

public class UserManagementTest extends BaseService{
	
	AuthenticationService authenticationService = new AuthenticationService();
	UserManagementService userManagementService = new UserManagementService();
	
	//@Test
	public void verifyGetUserProfileTest() {
		
		  UserLoginRequest userLoginRequest = new UserLoginRequest("testuser101@test.com", "testuser101@test.com"); 
		  Response response = authenticationService.userLogin(userLoginRequest);
		  System.out.println(response.asPrettyString()); 
		  UserLoginResponse userLoginResponse = response.as(UserLoginResponse.class);
		  System.out.println(userLoginResponse.getToken());
		  
		  Assert.assertEquals(response.getStatusCode(), 200);
		  Assert.assertEquals(userLoginResponse.getEmail(), "testuser101@test.com");
		  
		  response  = userManagementService.getUserProfile(userLoginResponse.getToken());
		  Assert.assertEquals(response.getStatusCode(), 200);
		  UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
		  System.out.println(userProfileResponse.getId());	
	}
	
	//@Test
	public void verifyUpdateUserProfileTest() {
		
		  UserLoginRequest userLoginRequest = new UserLoginRequest("testuser101@test.com", "testuser101@test.com"); 
		  Response response = authenticationService.userLogin(userLoginRequest);
		  System.out.println(response.asPrettyString()); 
		  UserLoginResponse userLoginResponse = response.as(UserLoginResponse.class);
		  System.out.println(userLoginResponse.getToken());
		  
		  Assert.assertEquals(response.getStatusCode(), 200);
		  Assert.assertEquals(userLoginResponse.getEmail(), "testuser101@test.com");
		  
		  UserProfileRequest userProfileRequest = new UserProfileRequest.Builder()
				  .firstName("testuser101@test.com")
				  .lastName("testuser101@test.com")
				  .email("testuser101@test.com")
				  .mobileNumber("1525547072")
				  .build();
		  
		  response  = userManagementService.updateUserProfile(userLoginResponse.getToken(), userProfileRequest);
		  Assert.assertEquals(response.getStatusCode(), 200);
		  UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
		  System.out.println(userProfileResponse.getId());	
	}	
	
}
