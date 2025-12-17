package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractPage;

public class LandingPage extends AbstractPage{

	public WebDriver driver;

	public LandingPage(WebDriver driver)
	{
		 super(driver);
		 this.driver = driver;
		 PageFactory.initElements(driver,this);
	}


	//WebElement UserEmail = driver.findElement(By.xpath("//input[@id='userEmail']"));
	@FindBy(xpath="//input[@id='userEmail']")
	WebElement UserEmail;


	//WebElement Password = driver.findElement(By.xpath("//input[@id='userPassword']"));
	@FindBy(xpath="//input[@id='userPassword']")
	WebElement Password;


	//WebElement LoginBtn = driver.findElement(By.xpath("//input[@id='login']"));
	@FindBy(xpath="//input[@id='login']")
	WebElement LoginBtn;

	@FindBy(css ="#toast-container")
	WebElement errorMessage;


	public ProductCataloguePage loginPage(String email, String password)
	{
		UserEmail.sendKeys(email);
		Password.sendKeys(password);
		LoginBtn.click();

		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * //WebElement loginButton = driver.findElement(By.id("login"));
		 *
		 * // Scroll into view in case headless hides it ((JavascriptExecutor)
		 * driver).executeScript("arguments[0].scrollIntoView(true);", LoginBtn);
		 *
		 * // Ensure visible and clickable
		 * wait.until(ExpectedConditions.elementToBeClickable(LoginBtn));
		 *
		 * // JS click (safer for headless mode) ((JavascriptExecutor)
		 * driver).executeScript("arguments[0].click();", LoginBtn);
		 */
		ProductCataloguePage pcp = new ProductCataloguePage(driver);
		return pcp;
	}

	public String getErrorMessage()
	{
		return errorMessage.getText();
	}
}
