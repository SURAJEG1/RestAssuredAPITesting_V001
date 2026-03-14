package day1_RestAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetMethod {
	
	@Test
	void test001_GetRequest() 
	{
		Response res = RestAssured.get("https://thetestingworldapi.com/Help/Api/GET-api-technicalskills");
		System.out.println(res.asString());
		System.out.println("Status Code : " + res.getStatusCode());
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
