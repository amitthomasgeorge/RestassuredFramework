package Testscript;
import generics.Autoconstant;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
public class Getoperation extends Base {

	@Test
	public void getRepository() throws Exception {
		given()
		.pathParams("owner", data.readData("owner"))
		.pathParams("repo", data.readData("repo"))
		.when()
		.get(Autoconstant.getrepo)
		.then()
		.statusCode(200)
		.log().all();
	}
}
