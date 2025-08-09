package Hook;

import generics.Datautilities;
import io.cucumber.java.Before;
import  io.restassured.RestAssured;



public class Hooks {
	public  static Datautilities data;
	@Before
	public void setup() throws Exception {
		data=new Datautilities();
		RestAssured.baseURI=data.readData("baseurl");
	
	}
}
