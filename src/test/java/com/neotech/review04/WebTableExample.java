package com.neotech.review04;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.neotech.utils.BaseClass;

public class WebTableExample extends BaseClass {

	public static void main(String[] args) throws InterruptedException {

		setUp();

		Thread.sleep(2000);

		// Find the number of rows
		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
		System.out.println("the number of rows in the table is --> " + rows.size());

		// Find the number of columns in Messi's row
		List<WebElement> columns = driver.findElements(By.xpath("//table/tbody/tr[5]/td"));
		System.out.println("The nubmer of columnts in the table is --> " + columns.size());

		// Find the number of cells in the table
		List<WebElement> cells = driver.findElements(By.xpath("//table/tbody/tr/td"));
		System.out.println("The number of cells is --> " + cells.size());

		System.out.println("--------------------------");

		// If i want to print the first row of the table

		// 1st way, Static way, locating all the WebElements at once
		List<WebElement> firstRowList = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
		for (WebElement el : firstRowList) {
			System.out.print(el.getText() + " | ");
		}
		System.out.println();

		// 2nd way, dynamic way

		// table/tbody/tr[1]/td[2]

		for (int i = 1; i <= columns.size(); i++) {

			String path = "//table/tbody/tr[1]/td[" + i + "]";
			// System.out.println(path);

			WebElement el = driver.findElement(By.xpath(path));
			System.out.print(el.getText() + " | ");
		}

		System.out.println();

		System.out.println("-------------------------------");
		System.out.println("Lets print all the cells of all the rows");
		System.out.println("--------------------------------");

		for (int row = 1; row <= rows.size(); row++) { // iterating the rows

			// to skip the last column we said --> col < columns.size()
			for (int col = 1; col < columns.size(); col++) {

				// table/tbody/tr[7]/td[3]
//				String path = "//table/tbody/tr[" + row + "]/td[" + col + "]";
//				System.out.println(path);
				WebElement el = driver.findElement(By.xpath("//table/tbody/tr[" + row + "]/td[" + col + "]"));
				System.out.print(el.getText() + " | ");

			}
			System.out.println();
		}

		tearDown();
	}

}
