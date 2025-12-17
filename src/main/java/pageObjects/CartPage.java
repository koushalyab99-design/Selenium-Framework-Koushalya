package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractPage;

public class CartPage extends AbstractPage {

	public WebDriver driver;

	public CartPage(WebDriver driver)
	{
		 super(driver);
		 this.driver = driver;
		 PageFactory.initElements(driver,this);
	}


	 @FindBy(xpath ="//div[@class='cartSection']/h3")
	 List <WebElement> ItemsInCart;

	 @FindBy(xpath ="//li[@class='totalRow']/button")
	 WebElement checkOut;

	 public Boolean validateItemsInCart(String productName1)
	 {
		// Boolean match = null;
	     for (WebElement ItemIncart: ItemsInCart)
	     {

	        if(ItemIncart.getText().equalsIgnoreCase(productName1))
	        {
	        	return true;
	        }

	     }
	     return false;

	 }

	   public CheckoutPage clickCheckoutButton()
	   {

	     //click on checkout button


		   ScrolltoElement(checkOut);
		   waitForElementtobeClickable(checkOut);
		  checkOut.click();
		  CheckoutPage cop=new CheckoutPage(driver);
		  return cop;

	   }

}

