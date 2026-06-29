package day1restassured;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class HttpsrequestPostHashMap {
	// @Test()
	void createUserHashMap() {
		HashMap<String, Object> data = new HashMap<>();
		data.put("name", "padma");
		String courseArr[] = { "c", "c++" };
		data.put("courses", courseArr);
		given().header("Content-Type", "application/json").body(data).when()
				.post("https://jsonplaceholder.typicode.com/posts").then().statusCode(201)
				.body("name", equalTo("padma")).log().all();

	}

	// Post request body using external json file
	@Test
	void createUser() throws FileNotFoundException {
		File f = new File("C:\\Eclipse-Workspace\\RestAssuredTraining\\src\\test\\java\\day1restassured\\body.json");
		FileReader fr = new FileReader(f);
		JSONTokener jt = new JSONTokener(fr);
		JSONObject data = new JSONObject(jt);

		given().header("Content-Type", "application/json").body(data.toString()).when()
				.post("https://jsonplaceholder.typicode.com/posts").then().statusCode(201).log().all();
	}

}
