package com.neotech.review03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.neotech.utils.BaseClass;

public class HandlingFrames extends BaseClass {

	public static void main(String[] args) throws InterruptedException {

		setUp();

		WebElement iFrameElement = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(iFrameElement);

		WebElement ageBox = driver.findElement(By.id("age"));

		ageBox.sendKeys("30");
		Thread.sleep(2000);

		ageBox.clear();
		Thread.sleep(2000);

		ageBox.sendKeys("50");
		Thread.sleep(2000);

		driver.switchTo().defaultContent();

		driver.findElement(By.linkText("Nested iframes")).click();
		Thread.sleep(2000);

		driver.switchTo().frame("parent-frame");
		driver.switchTo().frame("child-frame");
		System.out.println(driver.findElement(By.tagName("p")).getText());

		tearDown();
	}

}
