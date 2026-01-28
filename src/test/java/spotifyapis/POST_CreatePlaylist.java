package spotifyapis;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class POST_CreatePlaylist {
	
	String playlistIdValue;
	@Test
	public void createPlaylist()
	{
		baseURI = "https://api.spotify.com/v1";
		
	Response resp = given()
		
		.pathParam("userId", "31jh6o7aovzflv6gzorakpzpvql4")
		
		.body("{\r\n"
				+ "    \"name\": \"24th Nov evening Playlist\",\r\n"
				+ "    \"description\": \"This is created using RestAssured\",\r\n"
				+ "    \"public\": false\r\n"
				+ "}")
		
		.header("Authorization", "Bearer BQAMuv54U2DXuuBsehAW-nDEte8lZPowjPwdnHFWVw2JDZafmEZMfPJSB33NR1-EgU1mPlp2xXmQqYhS1hrTAoSFKDDjcPsTLawPDf74JGSsyGLUCflbu7wm17HC0Elf8KsmEopRperXSuYUlZaWiiSKklU3A2JrRTkcQRq85fDaRsvuuDibqA1KlNwuT1ZKOqpU-dbVplpZtlKgsQhyTW71HTD3kZ2Y_OjateqzOXmUNjme-r9Qq6BQ3D6cwWXQSp9o-NcnSAZ-NvjW8PO-zXOm15zpADqgGRwFU--be0NuU4k9Kb89zS_HIiHVO8w")
		
		.header("Content-Type", "application/json")
		
		.log().all()
		
		.when()
		
		.post("users/{userId}/playlists")
		
		.then()
		
		.log().all()
		
		.extract()
		
		.response();
	
	JsonPath jp = resp.jsonPath();
	
	playlistIdValue = jp.getString("id");
		
	System.out.println("Playlist id value is "+playlistIdValue);
		
	}
	
	@Test
	public void getPlaylist()
	{
		baseURI = "https://api.spotify.com/v1";
		
		given()
		
		.pathParam("playlistId", playlistIdValue)
		
		.header("Authorization", "Bearer BQAMuv54U2DXuuBsehAW-nDEte8lZPowjPwdnHFWVw2JDZafmEZMfPJSB33NR1-EgU1mPlp2xXmQqYhS1hrTAoSFKDDjcPsTLawPDf74JGSsyGLUCflbu7wm17HC0Elf8KsmEopRperXSuYUlZaWiiSKklU3A2JrRTkcQRq85fDaRsvuuDibqA1KlNwuT1ZKOqpU-dbVplpZtlKgsQhyTW71HTD3kZ2Y_OjateqzOXmUNjme-r9Qq6BQ3D6cwWXQSp9o-NcnSAZ-NvjW8PO-zXOm15zpADqgGRwFU--be0NuU4k9Kb89zS_HIiHVO8w")
		
		.header("Content-Type", "application/json")
		
		.log().all()
		
		.when()
		
		.get("playlists/{playlistId}")
		
		.then()
		
		.log().all()
		
		.extract()
		
		.response();
	}


}
