package com.SauceDemo.TestCase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import com.SauceDemo.Pages.LoginSauceDemo;

import Library.Reusability;
import Utility.Helper;

public class TestCase {
	public WebDriver driver;
	@Test
	public void CheckValidUser() {
		WebDriver driver=Helper.startBrowser("Chrome", "https://www.saucedemo.com/");
		
		Reusability.capturedScreenShot(driver, "Step 1. Login To SauceDemo Application");
		LoginSauceDemo loginPage=PageFactory.initElements(driver,LoginSauceDemo.class);
		loginPage.login_EasyCal("standard_user", "secret_sauce");
		
		Reusability.capturedScreenShot(driver, "Step 2. Logout of the Application");
	}

}
