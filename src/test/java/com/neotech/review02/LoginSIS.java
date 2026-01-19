package com.neotech.review02;

import org.openqa.selenium.By;

import com.neotech.utils.BaseClass;
import com.neotech.utils.ConfigsReader;

public class LoginSIS extends BaseClass {
	
	public static void main(String[] args) throws InterruptedException {
		
		setUp();
		
		Thread.sleep(2000);	
		
		driver.findElement(By.id("tUsername")).sendKeys(ConfigsReader.getProperty("username"));	
		Thread.sleep(2000);

		driver.findElement(By.id("tPassword")).sendKeys(ConfigsReader.getProperty("password"));
		Thread.sleep(2000);

		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(2000);


		
		
		tearDown();
	}

}
