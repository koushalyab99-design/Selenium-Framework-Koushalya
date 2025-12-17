package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractPage;

public class CheckoutPage extends AbstractPage{

	public WebDriver driver;

	public CheckoutPage(WebDriver driver)
	{
		 super(driver);
		 this.driver = driver;
		 PageFactory.initElements(driver,this);
	}


	@FindBy (xpath="//input[@placeholder='Select Country']")
	WebElement CountryBtn;


	@FindBy (xpath="//div[@class='payment__shipping']//button")
	 List<WebElement> countriesList;

	 @FindBy (css =".btnn.action__submit.ng-star-inserted")
	 WebElement placeOrderBtn;

	By CountryElementsBy = By.cssSelector(".ta-results");

	public void selectCountry(String countryName)
	{
		waitForElementtobeClickable(CountryBtn);
		CountryBtn.sendKeys(countryName);
		waitForElementVisibility(CountryElementsBy);

		 boolean countrySelected = false;

	      while (!countrySelected) {
	          // Refetch the buttons every iteration

	          for (WebElement country : countriesList) {
	              String countryNamefromList = country.getText().trim();
	              if (countryNamefromList.equalsIgnoreCase(countryName)) {
	                  country.click();
	                  countrySelected = true;
	                  break;
	              }
	          }
	}

}


	public ConfirmationPage selectPlaceOrder()
	{
		waitForElementtobeClickable(placeOrderBtn);
		placeOrderBtn.click();
		ConfirmationPage cp1 = new ConfirmationPage(driver);
		return cp1;
	}

}
