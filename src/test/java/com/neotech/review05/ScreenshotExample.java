package com.neotech.review05;

import java.io.File;
import java.io.IOException;

import com.google.common.io.Files;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

public class ScreenshotExample extends CommonMethods {

	public static void main(String[] args) {

		setUp();

		wait(2);
		
		//taking the screenshot of the whole page
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File("screenshots/FacebookLogin.png");

		try {
			Files.copy(source, destination);
		} catch (IOException e) {
			System.out.println("Couldn;t save the screenshot");
			e.printStackTrace();
		}
		
		System.out.println("------------------");
		
		//taking the screenshot of a web-element
		WebElement form = driver.findElement(By.xpath("//form[@data-testid='royal_login_form']"));
		
		TakesScreenshot ts2 = (TakesScreenshot) form;
		File source2 = ts2.getScreenshotAs(OutputType.FILE);
		File destination2 = new File("screenshots/FacebookForm.png");
		
		try {
			Files.copy(source2, destination2);
		} catch (IOException e) {
			System.out.println("Couldn;t save the screenshot");
			e.printStackTrace();
		}
		

		tearDown();
	}

}
