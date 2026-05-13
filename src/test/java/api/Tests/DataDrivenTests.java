package api.Tests;

import org.testng.annotations.Test;

import api.EndPoints.GoRestEndPoints;
import api.Payload.User;
import api.Utilities.DataProviders;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class DataDrivenTests {
	
	User userPayload;
	int id;
	
	@Test(priority = 1, dataProvider = "dp", dataProviderClass = DataProviders.class)
	public void testPostUser(String name, String email, String gender, String status) {
		userPayload=new User();
		userPayload.setName(name);
		userPayload.setEmail(email);
		userPayload.setGender(gender);
		userPayload.setStatus(status);
		
		Response response=GoRestEndPoints.createUser(userPayload);
		id=response.jsonPath().getInt("id");
		response.then().log().all()
					.statusCode(201);
		
	}
	
	@Test(priority = 2)
	public void testGetUser() {	
		Response response=GoRestEndPoints.getUser(id);
		response.then().log().all()
					.statusCode(200);
		
	}
	
	@Test(priority = 3)
	public void testDeletUser() {	
		Response response=GoRestEndPoints.deleteUser(id);
		response.then().log().all()
					.statusCode(204);
		
	}
	

}
