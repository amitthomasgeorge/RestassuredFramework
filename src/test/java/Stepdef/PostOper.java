package Stepdef;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import generics.Datautilities;
import generics.Pojo;

public class PostOper {
	Datautilities datas=new Datautilities();
	RequestSpecification response;
	Response httpres;
	@When("set the post authentication")
	public void set_the_post_authentication() throws Exception {
		   response=RestAssured.given()
				   .auth().oauth2(datas.readData("token"));
	}

	@When("set the body for post")
	public void set_the_body_for_post() throws Exception {
		Pojo pobj=new Pojo(datas.readData("name"),datas.readData("description"));
		response=response.body(pobj);
	}

	@When("perform post operation with {string}")
	public void perform_post_operation_with(String string) {
	    httpres=response.when().post(string);
	}

	@Then("the response for post is {int}")
	public void the_response_for_post_is(Integer int1) {
	   httpres.then().statusCode(int1);
	}
}
