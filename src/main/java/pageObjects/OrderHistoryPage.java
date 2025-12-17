package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractPage;

public class OrderHistoryPage extends AbstractPage {

	public WebDriver driver;

	public OrderHistoryPage(WebDriver driver)
	{
		 super(driver);
		 this.driver = driver;
		 PageFactory.initElements(driver,this);
	}

	 @FindBy(xpath ="//tr/td[2]")
	 List <WebElement> ItemsInOrderPage;

	 public Boolean validateItemsInOrderPage(String productName1)
	 {
		// Boolean match = null;
	     for (WebElement ItemInOrderPage: ItemsInOrderPage)
	     {

	        if(ItemInOrderPage.getText().equalsIgnoreCase(productName1))
	        {
	        	return true;
	        }

	     }
	     return false;

	 }







}
