package abstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.CartPage;
import pageObjects.OrderHistoryPage;

public class AbstractPage {

	public WebDriver driver;


	public AbstractPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		 this.driver = driver;
		 PageFactory.initElements(driver,this);

	}

	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
    WebElement Cart;
	@FindBy(xpath ="//button[@routerlink='/dashboard/myorders']")
	WebElement OrdersLink;

	public CartPage goToCartPage()
	{
		Cart.click();
		CartPage cp = new CartPage(driver);
		return cp;
	}


	public OrderHistoryPage goToOrderPage()
	{
		OrdersLink.click();
		OrderHistoryPage ohp = new OrderHistoryPage(driver);
		return ohp;
	}

	public void waitForElementVisibility(By findBy)
	{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

	public void waitForElementInVisibility(By findBy)
	{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
    }

	public void waitForElementtobeClickable(WebElement element)
	{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(element));
    }

	public void ScrolltoElement(WebElement element)
	{
		    JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
}
