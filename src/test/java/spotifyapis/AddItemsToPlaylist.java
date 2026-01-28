package spotifyapis;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class AddItemsToPlaylist {
	
	String playlistIdValue;
	@Test
	public void addItemsToPlaylist()
	{
		baseURI = "https://api.spotify.com/v1";
		
	Response resp = given()
		
		.pathParam("playlistId", "6QwUTxnAT0Q5SHuPCu7Wnm")
		
		.body("{\r\n"
				+ "    \"uris\": [\r\n"
				+ "       \"spotify:track:5lKE040hUfDAKOR8HLG92p\",\r\n"
				+ "        \"spotify:track:1OITAIJq2m9UXAunCDGajT\",\r\n"
				+ "        \"spotify:track:4ulroyDK6rN73nVkCkWhur\"\r\n"
				+ "        \r\n"
				+ "    ],\r\n"
				+ "    \"position\": 0\r\n"
				+ "}")
		
		.header("Authorization", "Bearer BQDL8Gathmw2WcpRwDyC2O83jEz0Y6GawFBPT5Ewo6iItXBWrPTMw8u66AkFYYpFxtqkV9oLYaVBmBBNTyzC8Mdx6dEB-KOHi34bxYddbvsWQCtKxEntEHdkORWPFcpipcapjzDwWgH4ecfKBa2xI2asSzM-Ihw60E4uyK-bnrtj5z8h6sz6bWO7RWP16DZrl5f7163PMEx3JO2RLYIg1tskZ61O3V2Al5Ijz-HqnO3tW79CIjCa0ELi8VP4q0bu8zdCz0JXS-P7pZOHVBH2N7GO5w_jcNdeod6Q_YUe7KCuBcgAA4DSJcVPQNqmt3o")
		
		.header("Content-Type", "application/json")
		
		.log().all()
		
		.when()
		
		.post("/playlists/{playlistId}/tracks")
		
		.then()
		
		.log().all()
		
		.extract()
		
		.response();
		
	}

}
