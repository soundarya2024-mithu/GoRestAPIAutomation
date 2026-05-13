package api.EndPoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.Payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GoRestEndPoints {

	public static Response createUser(User payload) {
	Response response=	given()
			.header(BaseClass.Key,BaseClass.Value)
			.accept(ContentType.JSON)
			.contentType(ContentType.JSON)
			.body(payload)
		.when()
			.post(BaseClass.post_url);
	 return response;
	}
	
	public static Response updateUser(int id, User payload) {
		Response response=given()
							.header(BaseClass.Key, BaseClass.Value)
							.accept(ContentType.JSON)
							.contentType(ContentType.JSON)
							.body(payload)
							.pathParam("id", id)
						.when()
							.put(BaseClass.put_url);
		 return response;
	}
	
	public static Response getUser(int id) {
		Response response=given()
							.header(BaseClass.Key, BaseClass.Value)
							.pathParam("id", id)
							.accept(ContentType.JSON)
							.contentType(ContentType.JSON)
						.when()
							.get(BaseClass.get_url);
		return response;
							
	}
	
	public static Response deleteUser(int id) {
		Response response=given()
							.header(BaseClass.Key, BaseClass.Value)
							.pathParam("id", id)
							.accept(ContentType.JSON)
							.contentType(ContentType.JSON)
						.when()
							.delete(BaseClass.delete_url);
			return response;
	}
}
