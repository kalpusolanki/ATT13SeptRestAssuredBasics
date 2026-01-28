package assertionsusage;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class ValidateData {

	@Test
	public void validateDataFromResp() {
		baseURI = "https://api.getpostman.com";

		given()

//				.header("X-API-Key", "PMAK-691c92ee153ba2000198f49f-cc73b36fe5a8f88442ea29e5c09b34c36c")

				.log().all()

				.when()

				.get("/workspaces")

				.then()

				.log().all()

				.statusCode(200)// validate if status code is 200 or not

				.contentType(ContentType.JSON)// validate if the content type is json

				.header("Connection", "keep-alive")

				.body(containsString("type"))// validate if the provided string available inside the body or not

				.body("workspaces[13].id", equalTo("0df594df-b4a9-447b-ad81-59f70c5bfce4"))// validate the path inside
																							// the data for key and
																							// value

				.body("workspaces[13]", hasKey("createdBy"))// validate if there is a provided key available

				.body("workspaces[2]", hasEntry("id", "005e183a-8f7a-454c-beeb-c6b08472ee37"))// validate if there is
																								// any key value present

				.body("workspaces.name", contains("Team Workspace", "My Workspace", "ModifyingTest Workspace",
						"ATTObjectWorkspace", "Manual Workspace", "Latest workspace123", "ATT batch Workspace2",
						"Test workspaceevening", "ATT25JanPostmanWorkspace", "RestAssured workspace",
						"RestAssured workspace", "RestAssured workspace", "Manually created workspace",
						"workspace created through restassured", "updated ATT morning restassured",
						"ATT morning restassured post request", "workspacecreated using postman", "ATT20JanWorkspace",
						"UpdatedworkspaceATT20Jan", "ATT20RestAssuredWorkspace", "ATT20JanWorkspace3",
						"latestFeb23RestAssuredWorkspace", "modified workspace name ATT 6Apr",
						"Restassured workspace 29 May", "ATT11MayWorkspace by RestAssured",
						"ATT11MayWorkspace by RestAssured", "ATT11MayWorkspace by RestAssured",
						"Updated ATT11MayWorkspaceLatest by Code", "Restassured workspace 29 May",
						"ATT13July workspace", "ATT13JulyWorkspace Postman", "ATT13JulyWorkspace-RestAssured",
						"Manualtestingworkspacecreation", "ATT28SeptWorkspace", "ATT28SeptWorkspaceMorning",
						"ATT28SeptWorkspaceMorningByRestAssured", "ATT28SeptWorkspaceMorningByRestAssured",
						"New Workspace created manually", "New Workspace created manually", "Workspace Two",
						"19thMarchWorkspace", "19th March postman workspace", "ATT29MarchWorkspace-manual_UPDATED",
						"ATT29March Postman workspace", "ATT29March Postman workspace1",
						"ATT29March Postman workspace2", "ATT29March Postman workspace3",
						"ATT29March restassured workspace", "test att14 workspace", "ATT 14 june postman workspace",
						"ATT 14 - 2 june postman workspace", "ATT 14 june morning workspace",
						"ATT 14 june evening workspace", "ATT13SeptWorkspace", "ATT13SeptWorkspaceUsingRestAssured"))
				// validate if the values are available that too in the same order

				.body("workspaces.name", containsInAnyOrder("My Workspace", "Team Workspace", "ModifyingTest Workspace",
						"ATTObjectWorkspace", "Manual Workspace", "Latest workspace123", "ATT batch Workspace2",
						"Test workspaceevening", "ATT25JanPostmanWorkspace", "RestAssured workspace",
						"RestAssured workspace", "RestAssured workspace", "Manually created workspace",
						"workspace created through restassured", "updated ATT morning restassured",
						"ATT morning restassured post request", "workspacecreated using postman", "ATT20JanWorkspace",
						"UpdatedworkspaceATT20Jan", "ATT20RestAssuredWorkspace", "ATT20JanWorkspace3",
						"latestFeb23RestAssuredWorkspace", "modified workspace name ATT 6Apr",
						"Restassured workspace 29 May", "ATT11MayWorkspace by RestAssured",
						"ATT11MayWorkspace by RestAssured", "ATT11MayWorkspace by RestAssured",
						"Updated ATT11MayWorkspaceLatest by Code", "Restassured workspace 29 May",
						"ATT13July workspace", "ATT13JulyWorkspace Postman", "ATT13JulyWorkspace-RestAssured",
						"Manualtestingworkspacecreation", "ATT28SeptWorkspace", "ATT28SeptWorkspaceMorning",
						"ATT28SeptWorkspaceMorningByRestAssured", "ATT28SeptWorkspaceMorningByRestAssured",
						"New Workspace created manually", "New Workspace created manually", "Workspace Two",
						"19thMarchWorkspace", "19th March postman workspace", "ATT29MarchWorkspace-manual_UPDATED",
						"ATT29March Postman workspace", "ATT29March Postman workspace1",
						"ATT29March Postman workspace2", "ATT29March Postman workspace3",
						"ATT29March restassured workspace", "test att14 workspace", "ATT 14 june postman workspace",
						"ATT 14 - 2 june postman workspace", "ATT 14 june morning workspace",
						"ATT 14 june evening workspace", "ATT13SeptWorkspace", "ATT13SeptWorkspaceUsingRestAssured"))
				// validate if the values are available irrespective of their order
				.body("workspaces.name",
						hasItems("ModifyingTest Workspace", "ATTObjectWorkspace", "Manual Workspace",
								"Latest workspace123", "ATT batch Workspace2"))
				// validate if some of the values are available in the path or not

				.body("workspaces", hasSize(lessThan(60)))
				// validates if the size of the array is less than the provided value

				.body("workspaces.size()", greaterThan(50))
				// validate if the size is greater than a value

//				.body("workspaces", emptyArray())
				// it validates if the array available at the path is empty

				.body("workspaces[13].id", notNullValue())
				// it validates if there is not a null value available at the specific path

				.time(lessThan(1000l))
				// if the response time takes less / greater than the provided value
				.extract()

				.response();

	}
}
//{
//        "workspace": {
//        "id": "1f0df51a-8658-4ee8-a2a1-d2567dfa09a9",
//        "name": "Partner Workspace",
//        "type": "team",
//        "description": "This is a partner workspace.",
//        "visibility": "partner",
//        "createdBy": "12345678",
//        "updatedBy": "12345678",
//        "createdAt": "2022-07-06T16:18:32.000Z",
//        "updatedAt": "2022-07-06T20:55:13.000Z",
//        "about": "Partner workspace.",
//        "collections": [
//        {
//        "id": "12ece9e1-2abf-4edc-8e34-de66e74114d2",
//        "name": "Test Collection",
//        "uid": "12345678-12ece9e1-2abf-4edc-8e34-de66e74114d2"
//        }
//        ],
//        "environments": [
//        {
//        "id": "5daabc50-8451-43f6-922d-96b403b4f28e",
//        "name": "Test Environment",
//        "uid": "12345678-5daabc50-8451-43f6-922d-96b403b4f28e"
//        }
//        ],
//        "mocks": [
//        {
//        "id": "e3d951bf-873f-49ac-a658-b2dcb91d3289",
//        "name": "Test Mock",
//        "uid": "12345678-e3d951bf-873f-49ac-a658-b2dcb91d3289",
//        "deactivated": false
//        }
//        ],
//        "monitors": [
//        {
//        "id": "1e6b6cc1-c760-48e0-968f-4bfaeeae9af1",
//        "name": "Test Monitor",
//        "uid": "12345678-1e6b6cc1-c760-48e0-968f-4bfaeeae9af1",
//        "deactivated": false
//        }
//        ],
//        "apis": [
//        {
//        "id": "387c2863-6ee3-4a56-8210-225f774edade",
//        "name": "Test API",
//        "uid": "12345678-387c2863-6ee3-4a56-8210-225f774edade"
//        }
//        ],
//        "specs": [
//        {
//        "id": "73e15000-bc7a-4802-b80e-05fff18fd7f8",
//        "name": "Sample API",
//        "uid": "12345678-73e15000-bc7a-4802-b80e-05fff18fd7f8"
//        }
//        ],
//        "scim": {
//        "createdBy": "405775fe15ed41872a8eea4c8aa2b38cda9749812cc55c99",
//        "updatedBy": "405775fe15ed41872a8eea4c8aa2b38cda9749812cc55c99"
//        }
//        }
//        }