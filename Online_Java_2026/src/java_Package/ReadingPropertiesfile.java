package java_Package;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadingPropertiesfile {

	public static void main(String[] args) throws Exception {
		
		File src1 = new File("C:\\Users\\FD0489TU\\Online_Java_2026\\Repository\\config.properties");
		FileInputStream fis1 =new FileInputStream(src1);
		Properties pro1 = new Properties();
		pro1.load(fis1);
		
		File src2 = new File("C:\\Users\\FD0489TU\\Online_Java_2026\\Repository\\locators.properties");
		FileInputStream fis2 =new FileInputStream(src2);
		Properties pro2 = new Properties();
		pro2.load(fis2);
		
		File src3 = new File("C:\\Users\\FD0489TU\\Online_Java_2026\\Repository\\testdata.properties");
		FileInputStream fis3 =new FileInputStream(src3);
		Properties pro3 = new Properties();
		pro3.load(fis3);
		
		System.setProperty("webdriver.chrome.driver", "D:\\java\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); // implicit wait
		driver.get(pro1.getProperty("URL_1"));
		
		driver.findElement(By.xpath(pro2.getProperty("Email"))).sendKeys(pro3.getProperty("Testdata1"));
		driver.findElement(By.xpath(pro2.getProperty("Password"))).sendKeys(pro3.getProperty("Testdata2"));
		Thread.sleep(2000);
		driver.close();
		
		
		
		
		
	}

}
