package Testscript;
import org.testng.annotations.*;

import generics.Datautilities;
import static io.restassured.RestAssured.*;

public class Base {

	protected  Datautilities data;
	@BeforeMethod
	public void setup() throws Exception {
		data=new Datautilities();
		baseURI=data.readData("baseurl");
	}
	
	@AfterMethod
	public void teardown() {
//		Reporter.log("successfull",true);
	}
	
}
