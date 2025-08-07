package sel;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;



public class mouseHover {
	 public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System. setProperty ("webdriver chrome.driver", "C:/Automation software/chromedriver-win64/chromedriver-win64/chromedriver.exe");
 
		WebDriver driver = new ChromeDriver();
 
		driver.manage().window().maximize();
 
		driver.get("https://www.ebay.com/");
 
		Actions action = new Actions(driver);
 
		WebElement element = driver.findElement(By.linkText("Electronics"));

		//Mouse hover on Electronics 
 
		action.moveToElement(element).build().perform();
 
		Thread.sleep(3000);
 
		//Clicking on Apple
 
		WebElement element2 = driver. findElement (By.linkText("Apple"));
 
		action.moveToElement(element2).click().build().perform();
 
		Thread.sleep(3000);
		
		driver.quit();
}
	
}
