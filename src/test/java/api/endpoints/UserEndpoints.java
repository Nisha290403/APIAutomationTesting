package api.endpoints;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
//UserEndpoints.java
//Created for perform Create, Read, Update, Delete requests the user api.

public class UserEndpoints {

	public static Response createUser(User payload)
	{
		Response response = given()
		 	.contentType(ContentType.JSON)
		 	.accept(ContentType.JSON)
		 	.body(payload)
		 
		 .when()
		 .post(Routes.post_url);
		return response;
	}
	
	public static Response readUser(String username) {
	    return given()
	        .log().uri()  // ✅ Show the full resolved URL
	        .pathParam("username", username)
	    .when()
	        .get(Routes.get_url)
	        .then()
	        .log().body() // ✅ Show response body
	        .extract().response();
	}

	
	public static Response updateUser(String userName, User payload)
	{
		Response response = given()
		 	.contentType(ContentType.JSON)
		 	.accept(ContentType.JSON)
		 	.pathParam("username", userName)
		 	.body(payload)
		 
		 .when()
		 .put(Routes.update_url);
		return response;
	}
	
	public static Response deleteUser(String userName)
	{
		Response response =given()
				.pathParam("username", userName)
				
		.when()
			.get(Routes.delete_url);
		return response;
	}
}
