package com.neotech.review04;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.neotech.utils.BaseClass;

public class CalendarHandling extends BaseClass {

	public static void main(String[] args) throws InterruptedException {

		setUp();

		driver.findElement(By.linkText("Datepicker")).click();

		// Switching to the frame
		WebElement fr = driver.findElement(By.tagName("iframe"));
		driver.switchTo().frame(fr);

		WebElement dateTextBox = driver.findElement(By.id("datepicker"));
		dateTextBox.click();

		Thread.sleep(2000);

		String expectedMonthYear = "September 2026";

		while (true) {
			WebElement monthYear = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']"));
			String monthYearText = monthYear.getText();

			if (monthYearText.equals(expectedMonthYear)) {
				break;
			}

			driver.findElement(By.xpath("//span[text()='Next']")).click();
			Thread.sleep(500);

		}
		
		//Now we need to click on the correct date
		String expectedDay = "25";
		
		List<WebElement> days = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td"));
		
		// Iterate all the days until i find the 25th and click on it
		for (WebElement day : days) {
			
			if(day.getText().equals(expectedDay)) {
				//i found the correct day
				day.click();
				break;
			}
		}
		
		//Lets verify the we selected the correct date -> 09/25/2026
		String expectedDate = "09/25/2026";
		
		//Getting text from textbox
		String actualText1 = dateTextBox.getAttribute("value");
		//String actualText2 = dateTextBox.getDomAttribute("value");
		
		if(actualText1.equals(expectedDate)) {
			System.out.println("Test Passed!");
		} else {
			System.out.println("Test Failed!!");
		}
		

		Thread.sleep(2000);

		tearDown();
	}

}
