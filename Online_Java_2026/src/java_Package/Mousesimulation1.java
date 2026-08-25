package java_Package;

import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mousesimulation1 {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "D:\\java\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); // implicit wait
        driver.get("https://www.flipkart.com/ss-26-base-inline-at-store?pageUID=1787290015364");
        
        Thread.sleep(2000);
        
        WebElement mobiles = driver.findElement(By.xpath("//*[text()='Mobiles']"));
        Actions act = new Actions(driver);
        act.sendKeys(mobiles, Keys.ENTER).build().perform();
        System.out.println("Mobile actions clciked");
        
       WebElement home = driver.findElement(By.xpath("//*[text()='Home']"));
       act.contextClick(home).build().perform();
        
	} 

}
