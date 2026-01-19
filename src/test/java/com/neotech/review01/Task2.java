package com.neotech.review01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://demoqa.com/text-box");
		
		Thread.sleep(4000);
		
		WebElement userName = driver.findElement(By.cssSelector("input#userName"));
		userName.sendKeys("Erblin2131");
		Thread.sleep(2000);

		
		WebElement userEmail = driver.findElement(By.cssSelector("input#userEmail"));
		userEmail.sendKeys("qewqe@qrwqe.com");
		Thread.sleep(2000);

		
		WebElement userAddress = driver.findElement(By.cssSelector("textarea#currentAddress"));
		userAddress.sendKeys("123 Sessame st");
		Thread.sleep(2000);

		
		WebElement userPermanentAddress = driver.findElement(By.id("permanentAddress"));
		userPermanentAddress.sendKeys("123 Clap st");
		Thread.sleep(2000);

		
		WebElement submitButton = driver.findElement(By.xpath("//button[contains(text(), 'Submit')]"));
		submitButton.click();
		Thread.sleep(2000);
		

		
		
		
	}

}
