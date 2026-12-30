package com.baseclass;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;

import org.testng.annotations.Parameters;
import com.utilities.ExcelUtilitiesClass;
import com.utilities.PropertiesFileUtilityClass;
import com.utilities.WebDriverUtilityClass;

import pomPackage.LoginPage;


	public class BaseClass 

	{
		
		protected WebDriver driver;
		
		PropertiesFileUtilityClass propUt=new PropertiesFileUtilityClass();
		protected WebDriverUtilityClass web=new WebDriverUtilityClass();
		protected ExcelUtilitiesClass ex=new ExcelUtilitiesClass();
		
		//launch the browser
		@Parameters("browser")
		@BeforeClass(groups= {"smoke", "regression"})
		public void launchBrowser(@Optional("")String Browser) throws IOException 
		{
			System.out.println("hello");
			String browser=Browser;
            if(browser.equals("")) {
            	 browser = propUt.getPropertiesFile("browser");
            }
			
			if(browser.equals("chrome")) {
				ChromeOptions options=new ChromeOptions();
				Map<String, Object> prefs=new HashMap<>();
				prefs.put("profile.password_manager_leak_detection", false);
				options.setExperimentalOption("prefs", prefs);
				driver=new ChromeDriver(options);
				
			}
			if(browser.equals("firefox")) 
			{
				driver=new FirefoxDriver();
			}
			
			if(browser.equals("edge")) 
			{
				driver= new EdgeDriver();
			}
			System.out.println(browser);
			
			web.maximize(driver);
			web.implicitWait(driver);
			
			
		}
		
		  @BeforeMethod(groups= {"smoke", "regression"})
		  public void enterData() throws IOException, InterruptedException 
		  {
			 String url = propUt.getPropertiesFile("url");
			 driver.get(url);
			 String username = propUt.getPropertiesFile("username");
			 String password = propUt.getPropertiesFile("password");
			 
			 LoginPage l=new LoginPage();
			  l.loginPageintialization(driver);
			  l.getUsername().sendKeys(username);
			  Thread.sleep(2000);
			  l.getPassword().sendKeys(password);
			  Thread.sleep(2000);
			  l.getLoginBtn().click();
			  
		  }
		  
		  @AfterClass(groups= {"smoke", "regression"})
		  public void closeDriver() {
			 web.closeDriver(driver);
		  }
		  
		  
		
		
		

	}


