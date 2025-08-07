package sel;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
 


public class HtmlForiframe {
	
		public static void main(String[] args) {
			System.setProperty("webdriver chrome.driver",  "C:/Automation software/chromedriver-win64/chromedriver-win64/chromedriver.exe");
			
	        WebDriver driver = new ChromeDriver();
	 
	        try {
	            driver.manage().window().maximize();
	            driver.get("C:\\codgneh\\code.html");
	 
	            WebElement heading = driver.findElement(By.tagName("h1"));
	            System.out.println("Heading: " + heading.getText());
	 
	            List<WebElement> listItems = driver.findElements(By.tagName("li"));
	            System.out.println("List items count: " + listItems.size());
	 
	            WebElement link = driver.findElement(By.linkText("Visit Google"));
	            link.click();
	            System.out.println("Link: " + link.getAttribute("href"));
	            Thread.sleep(7000);
	        } catch (Exception e) {
	            System.out.println("❌ Test Failed: " + e.getMessage());
	        } finally {
	            driver.quit();
	        }
	    }
	 
	}


