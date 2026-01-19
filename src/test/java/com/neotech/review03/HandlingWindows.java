package com.neotech.review03;

import java.util.Set;

import org.openqa.selenium.By;

import com.neotech.utils.BaseClass;

public class HandlingWindows extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
		
		setUp();
		
		String mainWindow = driver.getWindowHandle();
		
		System.out.println(mainWindow);
		
		driver.findElement(By.id("tabButton")).click();
		Thread.sleep(2000);
		
		Set<String> allHandles = driver.getWindowHandles();
		
		for(String windowId : allHandles) {
			if(!windowId.equals(mainWindow)) {
				driver.switchTo().window(windowId);
				break;
			}
		}
		
		driver.findElement(By.name("q")).sendKeys("Neotech Academy");
		Thread.sleep(3000);
		
		
		tearDown();
	}

}
