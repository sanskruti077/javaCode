package sel;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	 

public class View_Locators {	
		    public static void main(String[] args) throws InterruptedException {
		        
		        // Set the path to chromedriver executable if not in system PATH
		System.setProperty("webdriver.chrome.driver", "C:/Automation software/chromedriver-win64/chromedriver-win64.exe");
		 
		        // Initialize WebDriver
		        WebDriver driver = new ChromeDriver();
		 
		        // Open web application
		driver.get("https://www.google.com/");
		 
		        // 1. Locator by ID
		WebElement username = driver.findElement(By.id("user-name"));
		        username.sendKeys("standard_user");
		 
		        // 2. Locator by Name
		WebElement password = driver.findElement(By.name("password"));
		        password.sendKeys("secret_sauce");
		 
		        // 3. Locator by Class Name
		        WebElement loginButton = driver.findElement(By.className("submit-button"));
		loginButton.click();
		 
		        // Wait for page load
		        Thread.sleep(2000);
		 
		        // 4. Locator by Tag Name
		        int buttonCount = driver.findElements(By.tagName("button")).size();
		        System.out.println("Number of buttons: " + buttonCount);
		 
		        // 5. Locator by Link Text
		        driver.findElement(By.linkText("About")).click();
		        Thread.sleep(2000);
		        driver.navigate().back();
		 
		        // 6. Locator by Partial Link Text
		        driver.findElement(By.partialLinkText("Log")).click();
		        Thread.sleep(2000);
		        driver.navigate().back();
		 
		        // 7. Locator by CSS Selector
		        WebElement addToCart = driver.findElement(By.cssSelector(".inventory_item button.btn_inventory"));
		addToCart.click();
		 
		        // 8. Locator by XPath
		        WebElement cart = driver.findElement(By.xpath("//a[@class='shopping_cart_link']"));
		cart.click();
		 
		        // Wait before closing
		        Thread.sleep(3000);
		 
		        // Close the browser
		        driver.quit();
		    }
	}
