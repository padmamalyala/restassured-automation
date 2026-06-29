package day1restassured;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class HeadersDemo {
//	@Test // This is header validation
	void headersTest() {

		given().when().get("https://www.google.com").then().header("Content-Type", "text/html; charset=ISO-8859-1")
				.header("Content-Encoding", "gzip").header("Server", "gws").log().all();
	}
//	@Test()// Here we are getting Info of header
	void getHeaderInsfo() {
		Response rs= given()
				.when().get("https://www.google.com");
				String headerValue= rs.getHeader("Server");
				System.out.println("The heade Server values is" +headerValue);
	}
	@Test()
	void multipleHeadersInfo() {
		Response rs = given()
				.when().get("https://www.google.com");
		Headers headersValues = rs.getHeaders();
		for( Header h:headersValues) {
			System.out.println(h.getName() +  ":" +h.getValue());
		}
	}
}
