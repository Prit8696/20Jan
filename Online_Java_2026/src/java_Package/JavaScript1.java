package java_Package;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript1 {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "D:\\java\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); // implicit wait
        driver.get("https://facebook.com");
        
        Thread.sleep(2000);
        
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        
        // locate webelement using javascript
        //jse.executeScript("document.getElementsByName('email').value='abc@gmail.com'");
        
        Thread.sleep(5000);
        jse.executeScript("window.scrollBy(0,500)");
        
        Thread.sleep(5000);
        jse.executeScript("window.scrollBy(0,-500)");
        

	}

}
