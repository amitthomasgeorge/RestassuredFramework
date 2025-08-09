package Stepdef;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetOper {
	
	RequestSpecification response;
	Response httpresponse;
	@When("set the get pathparams {string},{string}")
	public void set_the_get_pathparams(String string, String string2) {
	    response=RestAssured.given()
	    		.pathParam("owner", string)
	    		.pathParam("repo", string2);
	}

	@When("perform get operation with {string}")
	public void perform_get_operation_with(String string) {
	    httpresponse=response.when().get(string);
	}
	
	@Then("the response for get is {int}")
	public void the_response_for_get_is(Integer int1) {
		   httpresponse.then().statusCode(int1);
	}

}
