package pageobjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.Utilities;

public class LoginPageObjects extends Utilities {

	@FindBy(xpath = "//*[@id='username']")
	public static WebElement userName;

	@FindBy(xpath = "//*[@id='password']")
	public static WebElement password;

	@FindBy(xpath = "//*[@id='submit']")
	public static WebElement submitButton;
	
	@FindBy(xpath = "//div[text()='Your username is invalid!']")
	public static WebElement negativeUserName;
	
	@FindBy(xpath = "//div[text()='Your password is invalid!']")
	public static WebElement negativePassword;
	
	
	

}
