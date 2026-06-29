package day1restassured;

import java.util.HashMap;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;

public class HttpRequest2 {
	@Test()
	void createUser() {
		HashMap<String, Object> data = new HashMap<>();
		data.put("userId", 2);
		data.put("tittle", "Learning Automation testing");
		data.put("body", "Now learn Rest assured first");
		data.put("id", 101);
		given().header("Content-Type", "application/json").body(data).when()
				.post("https://jsonplaceholder.typicode.com/posts").then().statusCode(201).log().all();
	}

	@Test(dependsOnMethods = "createUser")
	void updateUser() {
		HashMap<String, Object> data = new HashMap<>();
		data.put("userId", 2);
		data.put("tittle", "Update Automation Testing");
		data.put("body", "Updating Rest assured");
		data.put("id", 101);
		given().header("Content-Type", "application/json").body(data).when()
				.put("https://jsonplaceholder.typicode.com/posts/1").then().statusCode(200).log().all();

	}

	@Test()
	void getUsers() {
		given().when().get("https://jsonplaceholder.typicode.com/posts").then().statusCode(200).log().all();
	}

	@Test()
	void removeUser() {
		given().when().delete("https://jsonplaceholder.typicode.com/posts/2").then()

				.statusCode(200).log().all();
	}

	@Test()
	void getUser() {
		given().when().get("https://jsonplaceholder.typicode.com/posts").then().statusCode(200
				).log().all();
	}
}
