package java_Package;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "D:\\java\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://google.com");
		// Thread.sleep(10000);
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); // implicit wait
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("How Stuff Works");

		// Handling auto suggestions
		List<WebElement> allsuggestion = driver.findElements(By.xpath("//ul[@role='listbox']//li"));
		System.out.println("Total element found : " + allsuggestion.size());

		//
		for (int i = 0; i < allsuggestion.size(); i++) {
			String expResult = "how stuff works science";
			if (allsuggestion.get(i).getText().equalsIgnoreCase(expResult)) {
				allsuggestion.get(i).click();
				break;
			}
		}
	}

}
