package com.exaample.ServerEmployee;

	import static io.restassured.RestAssured.*;
	import static org.hamcrest.Matchers.*;

	import org.junit.jupiter.api.BeforeAll;
	import org.junit.jupiter.api.Test;

	public class ServerEmployee {

	    @BeforeAll
	    static void setup() {
	        baseURI = "http://localhost";
	        port = 8080;
	    }

	    /**
	     * Test Case ID: TC_EMP_CTX_01
	     * Objective: Verify ServletContext reset after server restart
	     * Expected: Employee list should be empty
	     */
	    @Test
	    void verifyEmployeeListClearedAfterServerRestart() {

	        given()
	        .when()
	            .get("/employees")
	        .then()
	            .statusCode(200)
	            .body("size()", equalTo(0));
	    }
	}