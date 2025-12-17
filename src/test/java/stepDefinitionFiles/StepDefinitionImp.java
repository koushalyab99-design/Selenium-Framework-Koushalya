package stepDefinitionFiles;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.ConfirmationPage;
import pageObjects.LandingPage;
import pageObjects.ProductCataloguePage;
import testResources.BaseTest;

public class StepDefinitionImp extends BaseTest {

    public LandingPage landingpage;
    public ProductCataloguePage ProductCataloguePage;
    public CartPage CartPage;
    public CheckoutPage CheckoutPage;
    public ConfirmationPage ConfirmationPage;

	@Given("I landed on Ecommerce page")
	public void I_landed_on_Ecommerce_page() throws IOException
	{
		landingpage=launchApplication();
		
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void Logged_in_with_username_and_password(String username, String password)
	{
		System.out.println("USERNAME=["+username+"]");
	    System.out.println("PASSWORD=["+password+"]");
		
		ProductCataloguePage =landingpage.loginPage(username,password);
		
	}
	
	@When("^I add product (.+) to cart$")
	public void I_add_product_to_cart(String productName)
	{
		List<WebElement> products=ProductCataloguePage.getProductList();
		ProductCataloguePage.getProductByNameAndAddToCart(productName);
	}
	
	@And("^Checkout (.+) and submit the order$")
	public void Checkout_and_submit_the_order(String productName)
	{
		CartPage =  ProductCataloguePage.goToCartPage();

	     //validate products in cart

	    Boolean match = CartPage.validateItemsInCart(productName);
	    Assert.assertTrue(match);
	  //  Boolean match1= cp.validateItemsInCart(productName2);
	    //Assert.assertTrue(match1);

	     CheckoutPage= CartPage.clickCheckoutButton();
	     CheckoutPage.selectCountry("India");
	      ConfirmationPage=  CheckoutPage.selectPlaceOrder();
	}
	
	
	@Then("verify the {string} message is displayed on Confirmation Page")
	public void verify_message_is_displayed_on_Confirmation_Page(String message)
	{
		String Thankyoumessage =ConfirmationPage.getConfirmationMessage();

	      Boolean match2 = Thankyoumessage.equalsIgnoreCase(message);
	      Assert.assertTrue(match2);

	}
	
	@Then("{string} message is displayed")
	public void error_message_is_displayed(String message)
	{
		
		Assert.assertEquals(landingpage.getErrorMessage(),message);
	}
	
	
	
	
	
	
}
