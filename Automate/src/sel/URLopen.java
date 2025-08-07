package sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class URLopen {

public static void main(String[] args) throws InterruptedException {
	// TODO Auto-generated method stub
	System.setProperty("webdriver.chrome.driver", "C:/Automation/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://petstore.octoperf.com/");

// opening the URL

driver.manage().window().maximize();//for maximize view of screen

Thread.sleep(3000);

driver.findElement(By.linkText("Enter the Store")).click();

Thread.sleep(3000);

driver.findElement(By.partialLinkText("Sign")).click();

Thread.sleep(3000);

driver.findElement(By.name("username")).click();

Thread.sleep(3000);

driver.findElement(By.name("Username")).sendKeys("user");

Thread.sleep(3000);

driver.findElement(By.name("password")).clear();

Thread.sleep(3000);

driver.findElement(By.name("password")).sendKeys("j2ee");

Thread.sleep(3000);

driver.findElement(By.name("signon")).click();

Thread.sleep(3000);

driver.quit();
}

}






