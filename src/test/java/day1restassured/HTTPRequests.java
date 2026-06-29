package day1restassured;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

//given()- ContentType,authentication, header, cookies, path parameters, query parameters, body(prereq)
//when()- request type--Get, post, put, delete
//then()- Validation are done here- Status code, header, response, cookies.response body....
public class HTTPRequests {

	// @Test(priority=1)
	void getUsers() {
		given().when().get("https://jsonplaceholder.typicode.com/posts/1").then().statusCode(200).log().all();

	}

//@Test(priority=2)
	void getteUserPathparam() {

		given().pathParam("id", 1).when().get("https://jsonplaceholder.typicode.com/users/{id}").then().statusCode(200)
				.log().all();
	}

//@Test()
	void createUser() {
		HashMap<String, Object> data = new HashMap<>();
		data.put("tittle", "Automation Testing");
		data.put("body", "Learning Automation");
		data.put("userid", 2);
		given().header("Content-Type", "application/json").body(data).when()
				.post("https://jsonplaceholder.typicode.com/posts").then().statusCode(201)
				.body("tittle", equalTo("Automation Testing")).body("body", equalTo("Learning Automation"))
				.body("userid", equalTo(2))

				.log().all();

	}

	//@Test()
	void updatePartialdataUser() {
		HashMap<String, Object> data = new HashMap<>();
		data.put("tittle", "Rest Assured Automation Testing");
		given().header("Content-Type", "application/json").body(data).when()

				.patch("https://jsonplaceholder.typicode.com/posts/2").then().statusCode(200)
				.body("tittle", equalTo("Rest Assured Automation Testing")).log().all();
	}
	//@Test()
	void updateUser()
	{
		HashMap<String, Object> data = new HashMap<>();
		data.put("tittle", "Rest Assured Automation Testing");
		data.put("body", "Laerning Rest assured");
		data.put("userid", 3);
		given().header("Content-Type", "application/json").body(data).when()
		.put("https://jsonplaceholder.typicode.com/posts/2").then()
		.statusCode(200)
		.log().all();

	}
	//@Test()
	void removeUser() {
		given()
		.when()
		.delete("https://jsonplaceholder.typicode.com/posts/2")
		.then()
		.statusCode(200)
		.log().all();
	}
	/*A common ApI automation Flow 
	 * 1.post- create user
	 * 2. Get- Verify user details
	 * 3. put/patch- Update user
	 * 4.Get- Verify updated details
	 * 5. Delete- delete user
	 * 6. Get- Verify deletion (usually 404 )
	 */

}
