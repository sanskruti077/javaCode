package sel;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonEx {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:/Automation software/chromedriver-win64/chromedriver-win64.exe");
		WebDriver driver = new ChromeDriver();

       driver.get("https://www.calculator.net/mortgage-payoff-calculator.html");
		driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       Thread.sleep(3000);
       JavascriptExecutor js = (JavascriptExecutor) driver;
       WebElement element = driver.findElement(By.id("cpayoff1"));
       js.executeScript("argument[0].click();", element);
       Thread.sleep(3000);
	}


}


