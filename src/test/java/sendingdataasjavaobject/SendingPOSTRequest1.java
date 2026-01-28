package sendingdataasjavaobject;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.Test;

public class SendingPOSTRequest1 {
	
	
	@Test
	public void sendingDataAsJavaObject()
	{
		
		HashMap<String, String> zerothIndex = new HashMap<String, String>();
		
		zerothIndex.put("id", "1000");
		zerothIndex.put("type", "grains");
		
		
		HashMap<String, String> firstIndex = new HashMap<String, String>();
		
		firstIndex.put("id", "1001");
		firstIndex.put("type", "beverage");
			
		
		ArrayList<HashMap<String, String>> mainObject = new ArrayList<HashMap<String, String>>();
		
		mainObject.add(zerothIndex);
		mainObject.add(firstIndex);
	
		baseURI = "https://ec20aad3-feed-41d9-ade3-956884a287a8.mock.pstmn.io";
		
				given()
			
			.header("Content-Type", "application/json")
			
			.header("x-mock-match-request-body", "true")
			
			.body(mainObject)
			
			.log().all()
			
			.when()
			
			.post("att13sepeveningpostcall")
			
			.then()
			
			.log().all()
			
			.extract()
			
			.response();
		
		
	}

}
