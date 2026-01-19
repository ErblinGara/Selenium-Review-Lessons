package com.neotech.review03;

import java.time.Duration;

import org.openqa.selenium.By;

import com.neotech.utils.BaseClass;

public class ImplicitWaitDemo extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
		
		setUp();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("BtnStartDownload")).click();
		
		driver.findElement(By.xpath("//button[text()='Close']")).click();
		
		Thread.sleep(2000);
		
		
		tearDown();
	}

}
