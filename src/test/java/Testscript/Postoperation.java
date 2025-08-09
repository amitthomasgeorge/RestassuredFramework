package Testscript;
import static io.restassured.RestAssured.*;
import generics.Autoconstant;
import generics.Pojo;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;


public class Postoperation extends Base{

	@Test
	public void postOperation() throws Exception {
		Pojo pobj=new Pojo(data.readData("name"),data.readData("description"));
		given()
		.body(pobj)
		.auth().oauth2(data.readData("token"))
		.when()
		.post(Autoconstant.postrepo)
		.then()
		.statusCode(201)
		.log().all();
		
	}
}
