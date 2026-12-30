package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileUtilityClass 
{
 
	public String getPropertiesFile(String key) throws IOException 
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/config.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
		
		
	}
	

}
