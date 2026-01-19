package com.neotech.review04;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.neotech.utils.BaseClass;

public class Task1 extends BaseClass {

	public static void main(String[] args) {
		
		setUp();
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table2']/tbody/tr"));
		
		List<WebElement> cols = driver.findElements(By.xpath("//table[@id='table2']/tbody/tr[3]/td"));
		
		//List<WebElement> cells = driver.findElements(By.xpath("//table[@id='table2']/tbody/tr/td"));
		
		for (int row = 1; row <= rows.size(); row++ ) {
			
			for(int col = 1; col < cols.size(); col++) {
				
				//String path = "//table[@id='table2']/tbody/tr["+ row + "]/td["+ col +"]";
				WebElement el = driver.findElement(By.xpath("//table[@id='table2']/tbody/tr["+ row + "]/td["+ col +"]"));
				System.out.print(el.getText() + " | ");
				
			}
			System.out.println();
		}
		
		
		tearDown();
	}

}
