package services;

import java.util.HashMap;
import java.util.Map;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserService {
	
	public Response getAllUsers(int page) {

	    return RestAssured
	            .given()
	            .baseUri("https://reqres.in/api")
	            .when()
	            .get("/users?page=" + page);
	}

	public Response getUser(int userId) {

	    return RestAssured
	            .given()
	            .baseUri("https://reqres.in/api")
	            .when()
	            .get("/users/" + userId);
	}

	public Response createUser(String name, String job) {

	    Map<String, String> body = new HashMap<>();

	    body.put("name", name);
	    body.put("job", job);

	    return RestAssured
	            .given()
	            .baseUri("https://reqres.in/api")
	            .contentType(ContentType.JSON)
	            .body(body)
	            .post("/users");
	}
	
	public Response getDelayedUsers() {

	    return RestAssured
	            .given()
	            .baseUri("https://reqres.in/api")
	            .queryParam("delay", 3)
	            .when()
	            .get("/users");
	}
}
