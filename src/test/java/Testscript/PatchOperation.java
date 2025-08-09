package Testscript;
import static io.restassured.RestAssured.*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import generics.Autoconstant;
import generics.Pojo;

public class PatchOperation extends Base{
	
	@Test
	public void patchOperation() throws Exception {
		JSONObject jobj=new JSONObject();
		jobj.put("description", data.readData("updatedescription"));
		given()
		.body(jobj)
		.pathParam("owner", data.readData("owner"))
		.pathParam("repo", data.readData("repo"))
		.auth().oauth2(data.readData("token"))
		.when()
		.patch(Autoconstant.updaterepo)
		.then()
		.log().all()
		.statusCode(200);
	}
}
