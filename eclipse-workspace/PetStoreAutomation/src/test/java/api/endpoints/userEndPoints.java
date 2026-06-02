package api.endpoints;
import static io.restassured.RestAssured.given;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class userEndPoints {
	public static Response createUser(User payload){
		Response res=given()
			.contentType("application/json")
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(routes.post_url);
		return res;
		
	}
	public static Response readUser(String username,String pass){
		Response res=given()
			.queryParam("username",username)
			.queryParam("password",pass)
		.when()
			.get(routes.get_url);
		return res;
		
	}
	public static Response updateUser(User payload,String username){
		Response res=given()
			.contentType("application/json")
			.accept(ContentType.JSON)
			.pathParam("username", username)
			.body(payload)
		.when()
			.put(routes.put_url);
		return res;
		
	}
	public static Response deleteUser(String username){
		Response res=given()
			.pathParam("username", username)
		.when()
			.delete(routes.delete_url);
		return res;
		
	}
	
	
	

}
