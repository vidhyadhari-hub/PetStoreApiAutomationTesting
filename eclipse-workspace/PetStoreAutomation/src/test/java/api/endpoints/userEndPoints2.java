package api.endpoints;
import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class userEndPoints2 {
	//method getting urls from properties file
	public static ResourceBundle getURL() {
		ResourceBundle routes=ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response createUser(User payload){
		String post_url=getURL().getString("post_url");
		Response res=given()
			.contentType("application/json")
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(post_url);
		return res;
		
	}
	public static Response readUser(String username,String pass){
		String get_url=getURL().getString("get_url");
		Response res=given()
			.queryParam("username",username)
			.queryParam("password",pass)
		.when()
			.get(get_url);
		return res;
		
	}
	public static Response updateUser(User payload,String username){
		String put_url=getURL().getString("put_url");
		Response res=given()
			.contentType("application/json")
			.accept(ContentType.JSON)
			.pathParam("username", username)
			.body(payload)
		.when()
			.put(put_url);
		return res;
		
	}
	public static Response deleteUser(String username){
		String delete_url=getURL().getString("delete_url");
		Response res=given()
			.pathParam("username", username)
		.when()
			.delete(delete_url);
		return res;
		
	}
	
	
	

}
