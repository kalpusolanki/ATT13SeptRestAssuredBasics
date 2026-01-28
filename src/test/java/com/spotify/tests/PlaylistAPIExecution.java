package com.spotify.tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.spotify.pojo.Playlist;

import authmanager.TokenGenerator;
import specbuilders.SpecBuilders_V2;

public class PlaylistAPIExecution {
	String	playlistId;
	@Test
	public void creationOfUser() {

		Playlist reqPlaylist = new Playlist();
		reqPlaylist.setName("26th Nov Playlist");
		reqPlaylist.setDescription("This is the playlist created using pojo");
		reqPlaylist.setPublic(false);

		Playlist responseObject = given(SpecBuilders_V2.reqSpec(TokenGenerator.getToken()))

				.body(reqPlaylist)

				.when()

				.post("users/31jh6o7aovzflv6gzorakpzpvql4/playlists")

				.then()
				
				.spec(SpecBuilders_V2.resSpec(201))
				
				.extract()

				.response().as(Playlist.class);// deserialization

		String nameOfPlaylistFromResponse = responseObject.getName();
		
		String nameFromRequest = reqPlaylist.getName();
		
		Assert.assertEquals(nameOfPlaylistFromResponse, nameFromRequest);
		
		playlistId= responseObject.getId();
	
	}
	
	@Test
	public void getPlaylist()
	{
		Playlist resPlaylistObj = given(SpecBuilders_V2.reqSpec(TokenGenerator.getToken()))
		
		.pathParam("playlistId", playlistId)
		
		.when()
		
		.get("playlists/{playlistId}")
		
		.then()
	
		.spec(SpecBuilders_V2.resSpec(200))
		
		.extract()
		
		.response().as(Playlist.class);
		
		String idFromResponse = resPlaylistObj.getId();
		
		Assert.assertEquals(idFromResponse, playlistId);
		
		
	}


}
