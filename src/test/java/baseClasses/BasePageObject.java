package baseClasses;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePageObject {
	protected WebDriver driver;
	protected WebDriverWait wait;
	Actions action;
	 
	 public  BasePageObject(WebDriver driver) {
			this.driver = driver;
			wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			action = new Actions(driver);
		}

	 public void insertData(WebElement element, String inptText) {
		 wait.until(ExpectedConditions.visibilityOf(element));
		 element.clear();
		 element.sendKeys(inptText);
	 }
	 
	 public void clickElement(WebElement element) {
		 wait.until(ExpectedConditions.elementToBeClickable(element));
	
//		 action.moveToElement(element).perform();
		 action.scrollToElement(element).build().perform();
		 element.click();
	 }
}
