package com.neotech.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigsReader {
	
	private static Properties prop;
	/**
	 * This method will read the properties file
	 * @param filePath
	 */
	public static void readProperties(String filePath) {
		
		try {
			FileInputStream fis = new FileInputStream(filePath);
			prop = new Properties();
			prop.load(fis);
		} catch (IOException e) {
			System.out.println("The file path is wrong");
			e.printStackTrace();
		}
		
	}
	
	/**
	 * This method will return the value for a specific key
	 * @param key
	 * @return
	 */
	public static String getProperty(String key) {
		return prop.getProperty(key);
		
	}

}
