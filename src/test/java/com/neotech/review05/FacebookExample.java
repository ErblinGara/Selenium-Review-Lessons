package com.neotech.review05;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.neotech.utils.CommonMethods;

public class FacebookExample {
	
	public static String url = "https://www.facebook.com/";

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		//you can specify the version of Chrome browser you want to use
		//options.setBrowserVersion("128");
		
		WebDriver driver = new ChromeDriver(options);	
		
		driver.get(url);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.id("email")).sendKeys("erblin.gara");
		driver.findElement(By.id("pass")).sendKeys("connection049655322");
		
		driver.findElement(By.xpath("//button[@name='login']")).click();
		
		CommonMethods.waitForClickablity(driver.findElement(By.xpath("//span[text()='Erblin Gara']")));
		
		CommonMethods.click(driver.findElement(By.xpath("//span[text()='Erblin Gara']")));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		for(int i = 1; i < 10; i++) {
			js.executeScript("window.scrollBy(0, 500);");
			Thread.sleep(500);

		}
		
		Thread.sleep(2000);
		driver.quit();
		
		
		
	}

}
