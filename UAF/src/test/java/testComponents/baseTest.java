package testComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import pages.LandingPage;

public class baseTest {

	LandingPage landingpage;
	WebDriver driver;

	
	public WebDriver DriverSetup() throws IOException {
		Properties prop = new Properties();
		prop.load(new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\java\\testData\\config.properties"));
		int timeout=Integer.parseInt(prop.getProperty("timeout"));
		String url=prop.getProperty("url");		
		
		if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();	
		}else if(prop.getProperty("browser").equalsIgnoreCase("edge")) {
			driver= new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
		driver.get(url);
		return driver;

	}

	@BeforeTest
	public LandingPage initiliseBrowser() throws IOException {
		driver=DriverSetup();
		landingpage = new LandingPage(driver);
		return landingpage;
	}
	
	@AfterTest
	public void tearDown() {
		driver.close();
	}
	
	
	public String takeScreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot  ts= (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		FileUtils.copyFile(source, dest);
		return dest.toString();
		
	}
	
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException {
		String jsonPath=System.getProperty("user.dir")+"";
		File file = new File(jsonPath);
		String json = FileUtils.readFileToString(file,StandardCharsets.UTF_8);
		
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(json, new TypeReference<List<HashMap<String,String>>>(){});
		return data;
		
	}

}
