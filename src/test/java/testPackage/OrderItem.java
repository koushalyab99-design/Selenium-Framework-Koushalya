package testPackage;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.ConfirmationPage;
import pageObjects.OrderHistoryPage;
import pageObjects.ProductCataloguePage;
import testResources.BaseTest;

public class OrderItem extends BaseTest{

	String productName1 = "iphone 13 pro";
	String productName2 = "ADIDAS ORIGINAL";
	String SelectedCountry = "British Indian Ocean Territory";


	@Test(dataProvider="getData")
	public  void OrderItem (HashMap <String ,String> input)throws IOException
	{
		// TODO Auto-generated method stub



		//driver initialization
		//in base test java file

		//webelements for login


		ProductCataloguePage pcp = lp.loginPage(input.get("email"),input.get("password"));


		//iterate through each element to get the desired item and add to cart

		List<WebElement> products=pcp.getProductList();


		//get product by name and add to cart

		pcp.getProductByNameAndAddToCart(input.get("productname"));
		//pcp.getProductByNameAndAddToCart(productName2);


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

		CartPage cp =  pcp.goToCartPage();

	     //validate products in cart

	    Boolean match = cp.validateItemsInCart(input.get("productname"));
	    Assert.assertTrue(match);
	  //  Boolean match1= cp.validateItemsInCart(productName2);
	    //Assert.assertTrue(match1);

	    CheckoutPage cop= cp.clickCheckoutButton();


	     //select country


	     cop.selectCountry(SelectedCountry);
	     ConfirmationPage cp1=  cop.selectPlaceOrder();

	       //Thankyou message assert


	     String Thankyoumessage =cp1.getConfirmationMessage();

	      Boolean match2 = Thankyoumessage.equalsIgnoreCase("Thankyou for the order.");
	      Assert.assertTrue(match2);


	}

	@Test(dependsOnMethods = {"OrderItem"},dataProvider="getData")
	public void orderHistory(HashMap <String ,String> input)
	{
		ProductCataloguePage pcp = lp.loginPage(input.get("email"),input.get("password"));
		OrderHistoryPage ohp =pcp.goToOrderPage();
		Boolean match = ohp.validateItemsInOrderPage(input.get("productname"));
		Assert.assertTrue(match);
		//Boolean match1 =ohp.validateItemsInOrderPage(productName2);
		//Assert.assertTrue(match1);

	}


	@DataProvider
	public Object[][] getData() throws IOException
	{
		/*
		 * HashMap <Object,Object>map = new HashMap<Object,Object>();
		 * map.put("email","koushalyab99@gmail.com"); map.put("password", "Kousi@2025");
		 * map.put("productname", "iphone 13 pro");
		 *
		 * HashMap <Object,Object>map1 = new HashMap<Object,Object>();
		 * map1.put("email","koushalyab99@gmail.com"); map1.put("password",
		 * "Kousi@2025"); map1.put("productname", "ADIDAS ORIGINAL");
		 */

		List<HashMap<String,String>> data =getJsonDataToMap("\\src\\test\\java\\testData\\data.json");
		return new Object [][] {{data.get(0)},{data.get(1)}};
		//return new Object [][] { {"koushalyab99@gmail.com","Kousi@2025","iphone 13 pro"},{"koushalyab99@gmail.com","Kousi@2025","ADIDAS ORIGINAL"}};
	}






	}


