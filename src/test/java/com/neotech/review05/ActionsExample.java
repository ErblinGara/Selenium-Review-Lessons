package com.neotech.review05;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.neotech.utils.CommonMethods;

public class ActionsExample extends CommonMethods {
	//http://webdriveruniversity.com/Actions/index.html
	public static void main(String[] args) {
		
		setUp();
		
		Actions action = new Actions(driver);
		
		WebElement draggable = driver.findElement(By.id("draggable"));
		WebElement droppable = driver.findElement(By.id("droppable"));
		
		action.dragAndDrop(draggable, droppable).perform(); // dont forget .perform() method at the end of action
		wait(4);
		
		//alternative method
		//action.clickAndHold(draggable).moveToElement(droppable).pause(1000).release().perform();
		
		WebElement dblClickButton = driver.findElement(By.id("double-click"));
		
		action.doubleClick(dblClickButton).perform();
		wait(4);
		
		List<WebElement> hoverButtons = driver.findElements(By.cssSelector("button.dropbtn"));
		
		for(WebElement btn : hoverButtons) {
			action.moveToElement(btn).pause(1000).perform();
		}
		
		wait(4);
		
		WebElement div = driver.findElement(By.id("click-box"));
		
		action.clickAndHold(div).pause(3000).release().pause(3000).clickAndHold(div).pause(1000).perform();
		
		wait(3);
		
		tearDown();
		
	}

}
