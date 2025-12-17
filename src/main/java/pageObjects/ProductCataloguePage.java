package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractPage;

public class ProductCataloguePage  extends AbstractPage{

	public WebDriver driver;

	public ProductCataloguePage(WebDriver driver)
	{
		 super(driver);
		 this.driver = driver;
		 PageFactory.initElements(driver,this);
	}

	//List<WebElement>products=driver.findElements(By.cssSelector(".mb-3"));
	@FindBy(css=".mb-3")
	List<WebElement> products;



	By productsBy = By.cssSelector(".mb-3");

	By toastPopUpBy = By.xpath("//div[@id='toast-container']");

	By animatedScreenBy = By.cssSelector(".ng-animating");

	By addToCartBy = By.cssSelector(".btn.w-10.rounded");

    public List<WebElement> getProductList()
    {
    	waitForElementVisibility(productsBy);
		return products;
    }


    public void getProductByNameAndAddToCart(String productName1)
    {
    	for (WebElement product : products) {
	    	String Item= product.findElement(By.cssSelector("b")).getText();

	    	if(Item.equalsIgnoreCase(productName1))
	    	{
	    		product.findElement(addToCartBy).click();
	    		waitForElementVisibility(toastPopUpBy);
	    		waitForElementInVisibility(animatedScreenBy);
	    	}


	     }

    }




}
