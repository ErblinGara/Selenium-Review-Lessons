package com.neotech.review01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AmazonSearchCSS {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new FirefoxDriver();

		driver.navigate().to("https://www.amazon.com");

		Thread.sleep(2000);

		WebElement searchBar = driver.findElement(By.cssSelector("input#twotabsearchtextbox"));
		searchBar.sendKeys("Christmas socks");
		Thread.sleep(2000);

		WebElement searchButton = driver.findElement(By.cssSelector("input#nav-search-submit-button"));
		searchButton.click();
		Thread.sleep(2000);

		// There are 8 locators to find the elements in the DOM
		// id, name, className, tagName, linkText, partialLinkText, xPath, cssSelector

		driver.quit();

	}

}
