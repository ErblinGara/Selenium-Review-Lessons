package com.neotech.review06;

import com.neotech.pages.FileUploadPageElements;
import com.neotech.utils.CommonMethods;

public class FileUploadUsingPOM extends CommonMethods {

	public static void main(String[] args) {

		setUp();

		FileUploadPageElements fileUploadPage = new FileUploadPageElements();

		String filePath = System.getProperty("user.dir") + "/screenshots/FacebookForm.png";

		fileUploadPage.fileInput.sendKeys(filePath);
		// sendText(fileUploadPage.fileInput, filePath);

		wait(1);

		fileUploadPage.uploadBtn.click();
		// click(fileUploadPage.uploadBtn);

		wait(3);

		takeScreenshot("FileUploadResult.png");
		

		wait(3);

		tearDown();
	}

}
