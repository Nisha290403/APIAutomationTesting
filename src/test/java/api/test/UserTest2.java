package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.endpoints.UserEndpoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest2 {

	Faker faker;
	User userPayload; 
	
	public Logger logger;
	
	@BeforeClass
	public void setupData()
	{
		faker=new Faker();
		userPayload=new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		//logs
		logger = LogManager.getLogger(this.getClass());
		
		logger.debug("***debugging***");
	}
	
	@Test(priority=1)
	public void testPostUser()
	{
		logger.info("********Creating user*********");
		Response response=UserEndpoints2.createUser(userPayload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("Created user with username: " + userPayload.getUsername());
		logger.info("********User Created*********");

	
	}
	
	@Test(priority=2)
	public void testGetUserByName() {
	
		logger.info("********Getting user Details*********");

		System.out.println("Trying to GET user with username: " + userPayload.getUsername());

		Response response = UserEndpoints2.readUser(this.userPayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		logger.info("********Got user Details*********");
	}
	
	
	@Test(priority=3)
	public void testUpdateUserByName() {
	    // ✅ Do NOT change username – only update other fields
		logger.info("********Updating user Details*********");
		
	    userPayload.setFirstName(faker.name().firstName());
	    userPayload.setLastName(faker.name().lastName());
	    userPayload.setEmail(faker.internet().safeEmailAddress());

	    Response response = UserEndpoints2.updateUser(this.userPayload.getUsername(), userPayload);
	    response.then().log().body();

	    Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("Updated user with username: " + this.userPayload.getFirstName());
		logger.info("********User Updated Succesfully*********");

	    // ✅ Check if the user is updated
	   Response responseAfterUpdate = UserEndpoints2.readUser(this.userPayload.getUsername());
	   Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
	   logger.info("********Updating user Details*********");
	   
	}

	@Test(priority = 4)
	public void testDeleteUserByName() {
		
		logger.info("********Deleting user Details*********");
		
		Response response=UserEndpoints2.deleteUser(this.userPayload.getUsername());
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("********User details deleted successfully*********");
		
	}

	
	
}
