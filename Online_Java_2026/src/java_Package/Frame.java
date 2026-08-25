package java_Package;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "D:\\java\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); // implicit wait
		driver.get("https://paytm.com/");
		driver.findElement(By.xpath("//*[text()='Sign In']")).click();
		
		int allFrames = driver.findElements(By.tagName("iframe")).size();
		System.out.println("Total Frames : " + allFrames);
		
		for (int i=0; i<allFrames;i++) {
			
		driver.switchTo().frame(i);
		driver.switchTo().frame(i);
		
		String expText ="Open Paytm App";
		String actText = driver.findElement(By.xpath("//*[text()='Open Paytm App']")).getText();
		
		if(actText.equalsIgnoreCase(expText)) {
			System.out.println("Element found");
			break;
		}else {
			System.out.println("Element not found");
		}
			
			
			
			
			
			
			
			
			
		}
		
		
		
		
		
		

	}

}
