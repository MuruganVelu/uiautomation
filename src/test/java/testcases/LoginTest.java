package testcases;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.Test;

import page.LoginPage;
import testbase.TestBase;

public class LoginTest extends TestBase {

	@BeforeMethod
	public void setup() {
		launchApplication(properties.getProperty("browser"));
	}

	@Test
	public void loginTestValidation() {
		PageFactory.initElements(driver, LoginPage.class);
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(properties.getProperty("username"), properties.getProperty("password"));
	}
	
	@Test
	public void negativeUserNameTest() {
		PageFactory.initElements(driver, LoginPage.class);
		LoginPage loginPage = new LoginPage(driver);
		loginPage.negativeUserName(properties.getProperty("negativeUsername"), properties.getProperty("password"));
	}
	
	
	@Test
	public void negativePasswordTest() {
		PageFactory.initElements(driver, LoginPage.class);
		LoginPage loginPage = new LoginPage(driver);
		loginPage.negativePassword(properties.getProperty("username"), properties.getProperty("negativePassword"));
	}

	@AfterMethod
	public void closeBrowser() {
		try {
			driver.quit();
		} catch (Exception e) {
			// TODO: handle exception
		}

	}

}