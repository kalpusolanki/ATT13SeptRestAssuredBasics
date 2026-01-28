package serializationanddeserialization;

import org.testng.annotations.Test;

import pojo.Data;
import pojo.GetListOfUsersRequestBody;
import pojo.Meta;
import pojo.Support;

import static io.restassured.RestAssured.*;

import java.util.List;

public class Get_ListOfUsers {

	@Test
	public void getUsersList() {
		baseURI = "https://reqres.in";

		GetListOfUsersRequestBody respObject = given()

				.header("x-api-key", "reqres-free-v1")

				.log().all()

				.when()

				.get("/api/users?page=2")

				.then()

				.log().all()

				.extract()

				.response().as(GetListOfUsersRequestBody.class);

		Integer totalValue = respObject.getTotal();

		System.out.println("Total value is : " + totalValue);

		List<Data> listOfDataObject = respObject.getData();

		Data data = listOfDataObject.get(1);

		String lastNameValue = data.getLast_name();

		System.out.println(lastNameValue);// Ferguson

//	 WAP to print the firstname of user whose lastname is Lawson

		Support supportObject = respObject.getSupport();

		String textValue = supportObject.getText();

		System.out.println(textValue);

		Meta metaObject = respObject.get_meta();

		List<String> listOfString = metaObject.getFeatures();

		String value = listOfString.get(1);

		System.out.println(value);
		
		
List<Data> listOfData = respObject.getData();

int elementsInsideDataArray = listOfData.size();

for(int i=0; i<elementsInsideDataArray; i++)
{
	String firstNameValue = listOfData.get(i).getFirst_name();
	String lastNameValue1 = listOfData.get(i).getLast_name();
	
	if(lastNameValue1.equals("Lawson"))
	{
		System.out.println(firstNameValue);
	}
	
	
}

	}

}
