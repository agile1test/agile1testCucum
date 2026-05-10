package baseClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import pageObject.LoginPageObjects;
import pageObject.NavPageObjects;

public class BaseTest {
	protected static WebDriver driver;
	protected static NavPageObjects nav;
	protected static LoginPageObjects login;

	public static void testSetup(String browserName) {
		
		if (browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new ChromeDriver();
		}

		driver.get("https://agile1test.com/");
		driver.manage().window().maximize();

		nav = new NavPageObjects(driver);
		login = new LoginPageObjects(driver);
	}
	
	
	public static boolean assertText(String actual,String expected) {
		boolean assertText;
		if(actual.equals(expected)) {
			System.out.println("Text Matched! Test Passed!");
			assertText = true;
		}
		else {
			System.out.println("Text doesn't match. Test Failed!");
			assertText = false;
		}
		return assertText;
		
	}
	
	public static void testTeardown() {
		if(driver!=null) {
			driver.close();
		}
		else {
			System.out.println("Driver Null");
		}

	}
}
