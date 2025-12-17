package testPackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class SeleniumCodeForWebsite {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String productName1 = "iphone 13 pro";
		String SelectedCountry = "India";



		//driver initialization
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // global
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().window().maximize();

		//webelements for login


		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("koushalyab99@gmail.com");
		driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("Kousi@2025");

		driver.findElement(By.xpath("//input[@id='login']")).click();

		//iterate through each element to get the desired item and add to cart

	     List<WebElement>products=driver.findElements(By.cssSelector(".mb-3"));

	     for (WebElement product : products) {
	    	String Item= product.findElement(By.cssSelector("b")).getText();


	    	if(Item.equalsIgnoreCase(productName1))
	    	{
	    		product.findElement(By.cssSelector(".btn.w-10.rounded")).click();
	    		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div[@id='toast-container']"))));
	    		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	    	}


	     }

	    //wait till the add to cart pop up shows
	     // this below code is added above in if condition


		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath(
		 * "//div[@id='toast-container']"))));
		 *
		 * wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.
		 * cssSelector(".ng-animating"))));
		 */


	     //click on cart

	     driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();

	     //validate products in cart

	     List <WebElement> ItemsInCart = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
	     for (WebElement ItemIncart: ItemsInCart)
	     {

	        if(ItemIncart.getText().equalsIgnoreCase(productName1))
	        {
	        	Assert.assertTrue(true);
	        }

	     }


	     //click on checkout button
	     driver.findElement(By.xpath("//li[@class='totalRow']/button")).click();

	     //select country
	     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	  // Type country
	  driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("Ind");

	  // Wait until buttons are visible
	  wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".ta-results")));

	      boolean countrySelected = false;

	      while (!countrySelected) {
	          // Refetch the buttons every iteration
	          List<WebElement> countries = driver.findElements(By.xpath("//div[@class='payment__shipping']//button"));

	          for (WebElement country : countries) {
	              String countryName = country.getText().trim();
	              if (countryName.equalsIgnoreCase("India")) {
	                  country.click();
	                  countrySelected = true;
	                  break;
	              }
	          }


	      //place order

	          driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted")).click();

	       //Thankyou message assert

	          String Thankyoumessage = driver.findElement(By.cssSelector(".hero-primary")).getText().trim();
	          Boolean match = Thankyoumessage.equalsIgnoreCase("Thankyou for the order.");
	          Assert.assertTrue(match);







	}

	}
}

