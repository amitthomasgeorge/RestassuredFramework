package Stepdef;

import org.json.simple.JSONObject;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PatchOper {
	
	RequestSpecification response;
	Response httpresponse;
	@When("set the patch pathparams {string},{string}")
	public void set_the_patch_pathparams(String string, String string2) {
	   response=RestAssured.given()
			   .pathParam("owner", string)
			   .pathParam("repo", string2);
	}

	@When("set the patch authentication")
	public void set_the_patch_authentication() throws Exception {
		 response=response
				   .auth().oauth2(Hook.Hooks.data.readData("token"));
	}
	
	@When("perform patch operation with {string}")
	public void perform_patch_operation_with(String string) throws Exception {
		JSONObject jobj=new JSONObject();
		jobj.put("description", Hook.Hooks.data.readData("updatedescription"));
		httpresponse=response.body(jobj).when().patch(string);
	}

	@Then("the response for patch is {int}")
	public void the_response_for_patch_is(Integer int1) {
	    httpresponse.then().statusCode(int1);
	}
}
