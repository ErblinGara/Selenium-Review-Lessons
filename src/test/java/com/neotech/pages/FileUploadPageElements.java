package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.utils.CommonMethods;

public class FileUploadPageElements extends CommonMethods {
	// https://neotech.vercel.app/fileUpload

	@FindBy(id = "image_file")
	public WebElement fileInput;

	@FindBy(xpath = "//span[@id='btnUpload']")
	public WebElement uploadBtn;

	public FileUploadPageElements() {

		PageFactory.initElements(driver, this);

	}

}
