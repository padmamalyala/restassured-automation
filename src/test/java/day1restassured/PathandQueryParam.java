package day1restassured;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
public class PathandQueryParam {
	@Test()
	void testPathandQuery() {
		//https://jsonplaceholder.typicode.com/comments?postId=1&id=1
		given()
		.pathParam("mypath","comments")
		.queryParam("postId",1)
		.queryParam("id",1)
		.when()
		.get("https://jsonplaceholder.typicode.com/{mypath}")
		.then()
		.statusCode(200).log().all();
	}

}
