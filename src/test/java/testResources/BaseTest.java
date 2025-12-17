package testResources;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import pageObjects.LandingPage;

public class BaseTest {


	public WebDriver driver;
	public LandingPage lp;

	public WebDriver driverInitialization() throws IOException
	{
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\resources\\GlobalData.properties");

		prop.load(fis);

		//via command prompt
		String browserName =System.getProperty("browser")!=null ? System.getProperty("browser"):prop.getProperty("browser");

		//String browserName = prop.getProperty("browser");


		if(browserName.contains("chrome"))
		{
			ChromeOptions options = new ChromeOptions();

			if(browserName.contains("headless"))
			{
			options.addArguments("headless");
			options.addArguments("--headless=new");
			options.addArguments("--window-size=1920,1080");
			options.addArguments("--disable-gpu");
			options.addArguments("--no-sandbox");
			}

			driver = new ChromeDriver(options);
			driver.manage().window().setSize(new Dimension(1440,900));

		}

		else if (browserName.equalsIgnoreCase("edge"))
		{


			driver = new EdgeDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // global

		driver.manage().window().maximize();

		return driver;
	}


	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException
	{
		WebDriver driver =driverInitialization();

		driver.get("https://rahulshettyacademy.com/client");
	    lp = new LandingPage(driver);
		return lp;
	}

	@AfterMethod(alwaysRun = true)
	public void driverClose() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}

	public List<HashMap<String, String>> getJsonDataToMap(String filepath) throws IOException
	{

		// convert json to string
		String JsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir")+ filepath ),StandardCharsets.UTF_8);

		// convert string to hashmap -> jackson databind
		ObjectMapper om = new ObjectMapper();

		List<HashMap<String, String>>	data=om.readValue(JsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		return data;

	}

	public String takeScreenshot(String testCaseName, WebDriver driver) throws IOException
	{
		TakesScreenshot ts =(TakesScreenshot)driver;
		File src =ts.getScreenshotAs(OutputType.FILE);
		File destination = new File(System.getProperty("user.dir")+"\\src\\main\\java\\screenshot\\"+testCaseName+".png");
		FileUtils.copyFile(src, destination);
		return System.getProperty("user.dir")+"\\src\\main\\java\\screenshot\\"+testCaseName+".png";

	}

}
