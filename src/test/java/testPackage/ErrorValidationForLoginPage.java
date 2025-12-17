package testPackage;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import testResources.BaseTest;
import testResources.Retry;

public class ErrorValidationForLoginPage extends BaseTest{

	@Test(groups= {"ErrorValidation"}, retryAnalyzer = Retry.class)
	public  void ErrorValidation() throws IOException
	{
		// TODO Auto-generated method stub



		lp.loginPage("koushalyab99@gmail.com","Kousi@202");
		Assert.assertEquals(lp.getErrorMessage(),"Incorrect email or password.");


		//iterate through each element to get the desired item and add to cart



	}
}


