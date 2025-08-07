package sel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDemo {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver", "C:/Automation/chromedriver-win64/chromedriver-win64/chromedriver.exe");

		WebDriver driver =new ChromeDriver();
		driver.get("https://www.calculator.net/interest-calculator.html");
	
		driver.manage().window().maximize();
	
		WebElement element= driver.findElement(By.id("ccompound"));
		
		Select dropdown= new Select(element); 
	
		dropdown.selectByVisibleText("continuously");
		Thread.sleep(3000);
		
		dropdown.selectByIndex(1);// second element of the list cause it starts with 0 index
		
		Thread.sleep(3000);
		dropdown.selectByValue("quarterly");
		Thread.sleep(3000);
		
		
		List<WebElement> l1 =dropdown.getOptions();//list of elements in dropdown
		
		System.out.println(l1.size());
 
	}
 

 
	}


