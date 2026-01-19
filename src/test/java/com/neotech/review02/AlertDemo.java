package com.neotech.review02;

import org.openqa.selenium.By;

import com.neotech.utils.BaseClass;

public class AlertDemo extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
		
		setUp();
		
		Thread.sleep(1000);
		
		driver.findElement(By.id("btnAlert")).click();
		Thread.sleep(1000);
		
		driver.switchTo().alert().accept();
	//	driver.switchTo().alert().sendKeys("dwsadwqd");
		Thread.sleep(2000);

		
		driver.findElement(By.id("btnPrompt")).click();
		Thread.sleep(1000);
		
		driver.switchTo().alert().sendKeys("ewqewqe");
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		
	
		
		
		
		tearDown();

	}

}
