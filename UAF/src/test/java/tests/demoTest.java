package tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import testComponents.baseTest;

public class demoTest extends baseTest{

	
	@Test(dataProvider="getData")
	public void testMethod() {
		System.out.println("Test Method launched");
		
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data =getJsonDataToMap();
		return new Object[][] {{data.get(0)},{data.get(1)}};
		
	}
}
