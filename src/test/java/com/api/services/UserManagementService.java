package com.api.services;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserManagementService {
	
	public Response getUserProfile(String token) {
		
		return RestAssured.given()
		.header("Authorization", "Bearer " + token)
		.get("/api/users/profile");	
	}

	public Response updateUserProfile(String token, Object updateUserProfileRequest) {
		
		return RestAssured.given()
		.contentType(ContentType.JSON)
		.header("Authorization", "Bearer " + token)
		.body(updateUserProfileRequest)
		.put("/api/users/profile");
	}
}
