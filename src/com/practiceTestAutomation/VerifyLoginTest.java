package com.practiceTestAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class VerifyLoginTest {

	WebDriver driver;
	String url = "https://www.naukri.com/";

	@Test
	public void f() throws InterruptedException {
		
//		driver.findElement(By.cssSelector("#login_Layer")).click();
//		driver.findElement(By.xpath("(//label[contains(text(),'Email ID / Username')]/parent::node())/input")).sendKeys("akshayjadhav7464@gmail.com");
//		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");
//		Thread.sleep(2000);

		System.out.println("Page Title: " + driver.getTitle());
		Thread.sleep(2000);
	}

	@BeforeMethod
	public void beforeMethod() {
		driver = new ChromeDriver();
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\aksha\\Projects\\drivers\\edgedriver\\msedgedriver.exe");
		driver.manage().window().maximize();
		driver.get(url);
		System.out.println("Url entered successfully.");
		driver.manage().timeouts().implicitlyWait(Duration.ofNanos(8));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom = '50%'");
	}

	@AfterMethod
	public void afterMethod() {
		if (driver != null) {
			driver.quit();
		}
	}
}