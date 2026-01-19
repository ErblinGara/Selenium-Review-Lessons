package com.neotech.review03;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.neotech.utils.BaseClass;

public class HandlingAlerts extends BaseClass {

	public static void main(String[] args) throws InterruptedException {

		setUp();
		Thread.sleep(2000);

		driver.findElement(By.id("btnAlert")).click();
		Thread.sleep(2000);

		Alert alert = driver.switchTo().alert();
		System.out.println("The text of the alert is: " + alert.getText());

		alert.accept();
		Thread.sleep(2000);

		driver.findElement(By.id("btnDelayedAlert")).click();

		// 1. using hard code to synch with code speed with website
		// Thread.sleep(7000);
		// alert = driver.switchTo().alert();

		// 2. using WAIT to synch

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.alertIsPresent());

		alert = driver.switchTo().alert();

		Thread.sleep(2000);

		alert.accept();

		tearDown();

	}

}
