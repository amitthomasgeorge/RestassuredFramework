package Testscript;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import generics.Autoconstant;

public class DeleteOperation extends Base{
	@Test
	public void deleteOperation() throws Exception {
		given()
		.pathParam("owner", data.readData("owner"))
		.pathParam("repo", data.readData("repo"))
		.auth().oauth2(data.readData("token"))
		.when()
		.delete(Autoconstant.deleterepo)
		.then()
		.statusCode(204)
		.log().all();
	}
}
