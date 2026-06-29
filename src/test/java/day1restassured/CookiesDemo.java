package day1restassured;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class CookiesDemo {
//	@Test()
	void testCookies() {
		given().when().get("https://www.google.com").then()
				.cookie("AEC", "AdJVEasP_85hStE8zalnPe86uKQ37RTAoSrIWM9MUGSnbS6OAxZ1hxH0MA8")// will fail because Every
																								// time new cookie
																								// session created
				.log().all();
	}
	@Test()

	void getCookieInfo() {
		Response rs = when().get("https://www.google.com");
		// To get single cookie
		//String cookie_value = rs.getCookie("AEC");
		//System.out.println(cookie_value);
		// get all cookies
		Map<String, String> cookies_values = rs.getCookies();
		//System.out.println(cookies_values.keySet());
		for(String k: cookies_values.keySet()) {
			String cookieValue = rs.getCookie(k);
			System.out.println(k+"    "+cookieValue);
		}
		
		
	}
}
