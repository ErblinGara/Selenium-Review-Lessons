package com.neotech.review02;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.neotech.utils.BaseClass;

public class HarryPotterSearch extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
		
		setUp();
		Thread.sleep(2000);
		
		WebElement selectDDElement = driver.findElement(By.id("searchDropdownBox"));
		
		Select selectObject = new Select(selectDDElement);
		
//		List<WebElement> optionList = selectObject.getOptions();
//		for(WebElement option : optionList) {
//			System.out.println(option.getText());
//		}
		
		selectObject.selectByValue("search-alias=stripbooks");
		Thread.sleep(2000);
		
		WebElement searchTxt = driver.findElement(By.id("twotabsearchtextbox"));
		
		searchTxt.sendKeys("James Bond");
		Thread.sleep(1000);
		searchTxt.clear();
		Thread.sleep(1000);
		searchTxt.sendKeys("Harry Potter");
		Thread.sleep(1000);
		
		WebElement searchBtn = driver.findElement(By.id("nav-search-submit-button"));
		searchBtn.click();
		Thread.sleep(2000);
		
		
		
		tearDown();
	}

}
