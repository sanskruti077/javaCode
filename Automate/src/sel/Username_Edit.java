package sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Username_Edit {

		
			public static void main(String[] args) throws InterruptedException {
				
			 System.setProperty("webdriver.chrome.driver", "C:/Automation software/chromedriver-win64/chromedriver-win64/chromedriver.exe");
				WebDriver driver = new ChromeDriver();
				
				// opening the URL
				driver.get("https://petstore.octoperf.com");
				driver.manage().window().maximize();
				
				Thread.sleep(3000);
				driver.findElement(By.linkText("Enter the Store")).click();
				Thread.sleep(3000);
				driver.findElement(By.partialLinkText("Sign")).click();
				Thread.sleep(3000);
				driver.findElement(By.name("Username")).click();
				Thread.sleep(3000);
				driver.findElement(By.name("Username")).sendKeys("HER");
				Thread.sleep(3000);
				driver.findElement(By.name("password")).clear();
				Thread.sleep(3000);
				driver.findElement(By.name("password")).sendKeys("123455678");
				Thread.sleep(3000);
				driver.findElement(By.name("signon")).click();
				Thread.sleep(3000);
		}
	}