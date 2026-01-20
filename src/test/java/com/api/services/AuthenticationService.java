package com.api.services;

import java.util.HashMap;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthenticationService {
	
	public Response userLogin(Object userLoginRequest) {
		
		return RestAssured.given()
		.contentType(ContentType.JSON)
		.body(userLoginRequest)
		.post("/api/auth/login");
	}
	
	public Response userSignup(Object userSignupRequest) {
		
		return RestAssured.given()
		.contentType(ContentType.JSON)
		.body(userSignupRequest)
		.post("/api/auth/signup");
	}
	
	public Response userForotPassword(Object userSignupRequest) {
		
		return RestAssured.given()
		.contentType(ContentType.JSON)
		.body(userSignupRequest)
		.post("/api/auth/signup");
	}

	public Response userForgotPassword(String emailAddress) {
		
		HashMap<String, String> forgotPasswordPayload = new HashMap<String, String>();
		forgotPasswordPayload.put("email", emailAddress);
		
		return RestAssured.given()
				.contentType(ContentType.JSON)
				.body(forgotPasswordPayload)
				.post("/api/auth/forgot-password");
	}

}
