package testbase;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.xml.DOMConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import utilities.ExtentManager;

public class TestBase {

	public static WebDriver driver = null;
	public static Properties properties = null;

	@BeforeSuite
	public void loadpreConfig() {
		ExtentManager.setExtent();
		DOMConfigurator.configure("log4j.xml");

		try {
			loadPropertyFile();

		} catch (Exception e) {
			// TODO: handle exception
		}

	}

	public Properties loadPropertyFile() throws Exception {

		FileInputStream fileInputStream = new FileInputStream("config.properties");
		properties = new Properties();
		properties.load(fileInputStream);
		return properties;
	}

	public void launchApplication(String browserName) {
		try {
			if (browserName.equalsIgnoreCase("Chrome")) {
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("FireFox")) {
				driver = new FirefoxDriver();
			} else if (browserName.equalsIgnoreCase("Edge")) {
				driver = new EdgeDriver();
			}
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
			driver.get(properties.getProperty("url"));

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}
	@AfterSuite
	  public void afterSuite() {
	    ExtentManager.endReport();
	  }

}
