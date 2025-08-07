package sel;
 
import java.io.File;

import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		
		System.setProperty ("webdriver chrome.driver", "C:/Automation software/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
 
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		try {
		driver.findElement (By.name("ffsdfdf")).sendKeys("test");
		}
 
		catch( Exception e){
		System.out.println("There is an Exeception");
		File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);//takes screenshot
		FileUtils.copyFile(screenshotFile, new File("C:\\Screenshot\\screenshot1.png")); //screenshot folder path + name of image you would like
	}

}
}
