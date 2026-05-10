package day_1;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.restassured.response.Response;


import org.testng.annotations.Test;

/*given()
 content type, set cookies, add auth, add param, set headers info etc.
 */
/*when()
 get, post, put , delete.
 */
 /*then()
  validate status code, extract responses, extract headers and cookies and response body
 */

public class HTTPRequest {
	
	 @Test
	    void getUser()
	    {
	        given()
	        .header("x-api-key","reqres-free-v1")

	        .when()
	        .get("https://reqres.in/api/users?page=2")

	        .then()
	        .statusCode(200)
	        .body("page", equalTo(2))
	        .log().all();
	    }

	

	}


