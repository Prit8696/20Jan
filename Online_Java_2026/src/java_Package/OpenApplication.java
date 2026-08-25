package java_Package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenApplication {

	public static void main(String[] args) throws Exception {

		System.out.println();

		System.setProperty("webdriver.chrome.driver", "D:\\java\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		Thread.sleep(2000);
		driver.get("https://www.facebook.com/login/?next=https%3A%2F%2Fwww.facebook.com%2F");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("12345");
		Thread.sleep(2000);
		driver.manage().deleteAllCookies();

		Thread.sleep(2000);
		driver.navigate().to("https://www.google.com");

		Thread.sleep(2000);
		driver.navigate().refresh();

		Thread.sleep(2000);
		driver.navigate().back();

		Thread.sleep(2000);
		driver.navigate().forward();

		Thread.sleep(2000);
		System.out.println(driver.getCurrentUrl());

		Thread.sleep(2000);
		System.out.println(driver.getTitle());

		Thread.sleep(2000);
		driver.close();

	}

}
