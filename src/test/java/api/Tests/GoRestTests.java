package api.Tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.EndPoints.GoRestEndPoints;
import api.Payload.User;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class GoRestTests {
	
	User userPayload;
	Faker faker;
	int id;
	
	@BeforeClass
	public void dataSetup() {
		faker=new Faker();
		userPayload=new User();
		
		userPayload.setName(faker.name().fullName());
		userPayload.setEmail(faker.internet().emailAddress());
		userPayload.setGender("male");
		userPayload.setStatus("active");		
	}
	
	@Test(priority = 1)
	public void testCreateUser() {
		Response response=GoRestEndPoints.createUser(userPayload);
		response.then().log().all();
		id=response.jsonPath().getInt("id");
		response.then()
					.statusCode(201)
					.header("Content-Type", containsString("application/json"))
					.header("server", notNullValue())
					.time(lessThan(5000L))
					.body("name", equalTo(userPayload.getName()))
					.body("email", equalTo(userPayload.getEmail()))
					.body("gender", equalTo(userPayload.getGender()))
					.body("status", equalTo(userPayload.getStatus()));				
	}

	@Test(priority = 2)
	public void testUpdateUSer() {
		userPayload.setName(faker.name().fullName());
		userPayload.setStatus("inactive");
		Response response=GoRestEndPoints.updateUser(id, userPayload);
		response.then().log().all();
		response.then()
					.statusCode(200)
					.header("Content-Type", containsString("application/json"))
					.header("server", notNullValue())
					.time(lessThan(5000L))
					.body("name", equalTo(userPayload.getName()))
					.body("status", equalTo(userPayload.getStatus()));			
	}
	
	@Test(priority = 3)
	public void testGetUser() {
		Response response=GoRestEndPoints.getUser(id);
		response.then().log().all()
					.statusCode(200)
					.header("Content-Type", containsString("application/json"))
					.time(lessThan(5000L))
					.body("id", equalTo(id))
					.body("name", equalTo(userPayload.getName()))
					.body("email", equalTo(userPayload.getEmail()))
					.body("gender", equalTo(userPayload.getGender()))
					.body("status", equalTo(userPayload.getStatus()));				
	}
	
	@Test(priority = 4)
	public void testDeleteUser() {
		Response response=GoRestEndPoints.deleteUser(id);
		response.then().log().all()
						.statusCode(204);
	}
}
