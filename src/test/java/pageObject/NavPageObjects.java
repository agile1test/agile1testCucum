package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import baseClasses.BasePageObject;

public class NavPageObjects  extends BasePageObject{
	


	public NavPageObjects(WebDriver driver) {
		super(driver);
		
	}

	public WebElement lnkSignIn() {
		return driver.findElement(By.xpath("//a[@href='http://agile1test.com/pages/logi_form.php']"));
	}
	
	public void clickSignIn(){
		lnkSignIn().click();
	}
}
