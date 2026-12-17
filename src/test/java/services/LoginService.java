package services;

import java.util.HashMap;
import java.util.Map;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class LoginService {

	public Response login(String email, String password) {

	    Map<String, Object> body = new HashMap<>();

	    body.put("email", email);

	    if (password != null && !password.isEmpty()) {
	        body.put("password", password);
	    }

	    return RestAssured.given()
	            .baseUri("https://reqres.in/api")
	            .contentType(ContentType.JSON)
	            .body(body)
	            .when()
	            .post("/login");
	}


}
