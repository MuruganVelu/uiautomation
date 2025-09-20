package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import pageobjects.LoginPageObjects;
import utilities.Log;
import utilities.Utilities;

public class LoginPage extends LoginPageObjects {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void login(String userName, String password) {
		String expectedTitle = "Logged In Successfully | Practice Test Automation";

		try {
			PageFactory.initElements(driver, LoginPageObjects.class);
			Log.startTestCase("loginTest");
			Log.info("Enter Username");
			Utilities.elementDisplay(driver,LoginPageObjects.userName);
			Utilities.sendValues(LoginPageObjects.userName,userName);
			Utilities.waitTime(5000);
			Log.info("Enter Password");
			Utilities.elementDisplay(driver,LoginPageObjects.password);
			Utilities.sendValues(LoginPageObjects.password, password);
			Utilities.waitTime(5000);
			Log.info("user is going to click on Submit");
			Utilities.elementDisplay(driver,LoginPageObjects.submitButton);
            Utilities.click(submitButton, "Submit");
			String actualTitle = Utilities.getTitle(driver);
		    Log.info("Verifying if user is able to login");
			Assert.assertEquals(actualTitle, expectedTitle);
			Utilities.waitTime(5000);

		} catch (Exception e) {
			System.out.println(e);

		}

	}
	
	
	public void negativeUserName(String userName, String password) {
		String expectedTitle = "Logged In Successfully | Practice Test Automation";

		try {
			PageFactory.initElements(driver, LoginPageObjects.class);
			Log.startTestCase("loginTest");
			Log.info("Enter Username");
			Utilities.sendValues(LoginPageObjects.userName,userName);
			Utilities.waitTime(5000);
			Log.info("Enter Password");
			Utilities.sendValues(LoginPageObjects.password, password);
			Utilities.waitTime(5000);
			Log.info("user is going to click on Submit");
			Utilities.click(submitButton, "Submit");
			String actualTitle = Utilities.getTitle(driver);
		    Log.info("Verifying if user is able to login");
			Utilities.waitTime(5000);
			Log.info("Verifying Invalid UserName");
			Utilities.elementDisplay(driver, LoginPageObjects.negativeUserName);

		} catch (Exception e) {
			System.out.println(e);

		}

	}
	
	public void negativePassword(String userName, String password) {
		String expectedTitle = "Logged In Successfully | Practice Test Automation";

		try {
			PageFactory.initElements(driver, LoginPageObjects.class);
			Log.startTestCase("loginTest");
			Log.info("Enter Username");
			Utilities.sendValues(LoginPageObjects.userName,userName);
			Utilities.waitTime(5000);
			Log.info("Enter Password");
			Utilities.sendValues(LoginPageObjects.password, password);
			Utilities.waitTime(5000);
			Log.info("user is going to click on Submit");
			Utilities.click(submitButton, "Submit");
			String actualTitle = Utilities.getTitle(driver);
		    Log.info("Verifying if user is able to login");
			Utilities.waitTime(5000);
			Log.info("Verifying Invalid Password");
			Utilities.elementDisplay(driver, LoginPageObjects.negativePassword);


		} catch (Exception e) {
			System.out.println(e);

		}

	}
}
