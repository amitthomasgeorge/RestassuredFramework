package Stepdef;


import org.testng.Assert;

import generics.Datautilities;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class DeleteOper {
	Datautilities datas=new Datautilities();

	RequestSpecification response;
	Response httpresponse;
	
	@Given("baseurl is already set")
	public void baseurl_is_already_set() throws Exception {
		Assert.assertTrue(RestAssured.baseURI!=null,"baseuri ios not set");		
	}

	@When("set the authentication")
	public void set_the_authentication() throws Exception {
	   response=RestAssured.given()
			   .auth().oauth2(datas.readData("token"));
	}
	
	@When("set the pathparams {string},{string}")
	public void set_the_pathparams(String string, String string2) {
	    response=response.pathParam("owner", string)
	    		.pathParam("repo", string2);
	}
	

	@When("perform delete operation with {string}")
	public void perform_delete_operation_with(String string) {
	   httpresponse=response.when().delete(string);
	}
	
	@Then("the response is {int}")
	public void the_response_is(Integer int1) {
	   httpresponse.then().statusCode(int1);
	}
}
