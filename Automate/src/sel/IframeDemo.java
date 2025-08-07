package sel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeDemo 
{	 

public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:/Automation software/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("C:\\codgneh\\code.html");
		List<WebElement> iframeElements = driver.findElements(By.tagName("iframe"));
		System.out.println("Total no of iframes are : "+iframeElements.size());
		
		//switch by index to a frame
		driver.switchTo().frame(0);
		System.out.println("The frame source of index0 : "+ driver.getPageSource());
		driver.switchTo().defaultContent();
		
		//Switch by name
		driver.switchTo().frame("iframe2");
		System.out.println("The frame source of second frame is : "+ driver.getPageSource());
		
		driver.switchTo().defaultContent();
 
	}
}