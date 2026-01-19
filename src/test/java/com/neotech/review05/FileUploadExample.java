package com.neotech.review05;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

public class FileUploadExample extends CommonMethods {

	public static void main(String[] args) {

		setUp();

		String filePath = System.getProperty("user.dir") + "/screenshots/FacebookForm.png";
		//String filePath2 = System.getProperty("user.dir") + "/screenshots/FacebookLogin.png";

		WebElement upload1 = driver.findElement(By.id("image_file"));
		//WebElement upload2 = driver.findElement(By.id("image_file2"));

		sendText(upload1, filePath);
		wait(3);

		// sendText(upload2, filePath2);
		// wait(3);

		click(driver.findElement(By.id("btnUpload")));
		wait(2);

		// waitForClickablity(By.id("btnUpload2"));
		// click(driver.findElement(By.id("btnUpload2")));
		//wait(2);
		
		WebElement uploadSuccesfullText = driver.findElement(By.id("upload_response"));
		waitForVisibility(uploadSuccesfullText);
		
		String fileName = "";
		
		if (uploadSuccesfullText.getText().contains("File uploaded successfully!")) {
			System.out.println("Upload was successful");
			fileName = "passed/upload.png";
		} else {
			System.out.println("Could not upload the file");
			fileName = "failed/upload.png";

		}
		
		takeScreenshot(fileName);

		tearDown();
	}

}
