package dataextraction;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class ReadDataFromJsonFile {
	
	@Test
	public void readDataFromFile()
	{
	
			String filePath = System.getProperty("user.dir")+"\\src\\test\\resources\\SampleJson.json";
			
			File file = new File(filePath);
			
			
			JsonPath jp = new JsonPath(file);
			
			int valueOfPurchaseAmount = jp.getInt("dashboard.purchaseAmount");
			
			System.out.println(valueOfPurchaseAmount);//910
			
			int sizeOfCourse= jp.getInt("course.size()");//3
			
			System.out.println(sizeOfCourse);
//	Ques. WAP to validate the amount of individual course is equal to total amount	
			
			int sizeOfCourseArray = jp.getInt("course.size()");
		int sum = 0;	
	for(int i=0; i<sizeOfCourseArray; i++)
	{
		int costPrice = jp.getInt("course["+i+"].cost");
		int copiesCount = jp.getInt("course["+i+"].copies");
		
		sum  = sum + (costPrice*copiesCount);
	}
	
	System.out.println("Sum of all courses is : "+sum);
			
	
	int totalAmount = jp.getInt("dashboard.purchaseAmount");
	
	Assert.assertEquals(totalAmount, sum);
			
			
	}

}
