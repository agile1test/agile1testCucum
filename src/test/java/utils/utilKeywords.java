package utils;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.util.TimeUtils;

import baseClasses.BaseTest;

public class utilKeywords extends BaseTest {
		
			public void takeScreenshot(String scrnshtName) throws IOException {
				
				File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				File dest = new File("C:\\Users\\zahid\\workspaces\\August2025\\agileTestRawSel\\scrnsht\\"+scrnshtName+".png");
				FileUtils.copyFile(src, dest);
//				FileHandler.copy(src, dest);
			}
}
