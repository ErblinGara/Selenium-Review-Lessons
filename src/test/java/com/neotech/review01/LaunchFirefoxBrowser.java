package com.neotech.review01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchFirefoxBrowser {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		
		driver.navigate().to("https://www.nytimes.com/games/wordle/index.html");
		
		String currentURL = driver.getCurrentUrl();
		
		String title = driver.getTitle();
		
		System.out.println(currentURL);
		System.out.println(title);
		
		
		Thread.sleep(3000);
		
		driver.quit();
	}

}
