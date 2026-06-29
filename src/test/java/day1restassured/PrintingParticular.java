package day1restassured;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class PrintingParticular {
	@Test()
	void printParticular() {
		given()
		.when()
		.get("https://www.google.com")
		.then()
		//.log().cookies();
		//.log().body();
		.log().headers();
	}

}
