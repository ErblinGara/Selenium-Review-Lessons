package com.neotech.review02;

import org.openqa.selenium.By;

import com.neotech.utils.BaseClass;

public class Test2 extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
		
		setUp();
		Thread.sleep(2000);
		
		driver.findElement(By.id("email")).sendKeys("weqdqweqwe");
		Thread.sleep(2000);
		
		
		tearDown();

	}

}
