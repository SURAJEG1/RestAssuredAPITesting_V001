package day2_RestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Test_GetMethod {
	
	@Test
	public void test001() 
	{
		//Create (Response response) variable and save get status response variable
		Response response = RestAssured.get("https://thetestingworldapi.com/Help/Api/GET-api-technicalskills-id");
		System.out.println("Response Code :" + response.getStatusCode());
		System.out.println("Response Body :" + response.body().asString());
		System.out.println("Response Time :" + response.getTime());
		System.out.println("Response Header :" + response.getHeader("Content-Type"));
		
		//Validation status code
		//expected status code = 200
		
		int expectedStatusCode = 200;
		int ActucalStatusCode = response.getStatusCode();
		Assert.assertEquals(expectedStatusCode, ActucalStatusCode);
		
	}
	
	
	
	@Test
	public void test002() 
	{
		//given, when, then (BDD Cucumber Style)
		RestAssured.baseURI="https://thetestingworldapi.com/Help/Api/GET-api-technicalskills-id";
		RestAssured.given()
		.queryParam("page", "2")
		.when().get()
		.then().statusCode(200);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
