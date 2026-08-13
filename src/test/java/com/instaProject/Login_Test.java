package com.instaProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


public class Login_Test extends ListenersPro {

	@Test(retryAnalyzer=com.instaProject.RetryPro.class)
	public void loginTest() {
		WebDriver driver;
		driver= new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		SearchProducts lg= new SearchProducts(driver);
		lg.enterUserName("darling");
		lg.enterPassword("password");
		lg.loginn();
		Assert.assertEquals(driver.getTitle(),"Instagram");
	}
	
}
