package com.spotify.tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.spotify.pojo.Playlist;

import authmanager.TokenGenerator;
import io.restassured.RestAssured;
import specbuilders.SpecBuilders_V2;

public class NegativeScenarios {
	
	
	String	playlistId;
	@Test
	public void userShouldNotBeAbleToCreatePlaylist() {

		RestAssured.baseURI = "https://api.spotify.com/v1";
		Playlist reqPlaylist = new Playlist();
		reqPlaylist.setName("26th Nov Playlist");
		reqPlaylist.setDescription("This is the playlist created using pojo");
		reqPlaylist.setPublic(false);

				given()
				
				
				.header("Content-Type", "application/json")
				
				.header("Authorization", "Bearer hfkjsdfdsfhsdhfkjsdhfksjhfkshsdhksfhjh")

				.body(reqPlaylist)

				.when()

				.post("users/31jh6o7aovzflv6gzorakpzpvql4/playlists")

				.then()
				
				.spec(SpecBuilders_V2.resSpec(401))
				
				.extract()

				.response();// deserialization

		
	}

	
	@Test
	public void userShouldNotBeAuthorized() {

		RestAssured.baseURI = "https://api.spotify.com/v1";
		Playlist reqPlaylist = new Playlist();
		reqPlaylist.setName("26th Nov Playlist");
		reqPlaylist.setDescription("This is the playlist created using pojo");
		reqPlaylist.setPublic(false);

				given()
				
				
				.header("Content-Type", "application/json")
				
				.header("Authorization", "Bearer"+ " ")

				.body(reqPlaylist)

				.when()

				.post("users/31jh6o7aovzflv6gzorakpzpvql4/playlists")

				.then()
				
				.spec(SpecBuilders_V2.resSpec(400))
				
				.extract()

				.response();// deserialization

		
	}

}
