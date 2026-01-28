package specbuilders;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilders_V2 {
	
	
	public static RequestSpecification reqSpec(String token)
	{
	return new RequestSpecBuilder()

		.setBaseUri("https://api.spotify.com")
		.setBasePath("v1")
		.addHeader("Content-Type", "application/json")
		.addHeader("Authorization", "Bearer "+token)
		.log(LogDetail.ALL)
		.build();
	}
	
	public static ResponseSpecification resSpec(int stsCode) {
	return new ResponseSpecBuilder()

		.expectStatusCode(stsCode)
		.expectContentType(ContentType.JSON)
		.log(LogDetail.ALL)
		.build();
	}

}
