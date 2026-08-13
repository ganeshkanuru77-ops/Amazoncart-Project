package com.instaProject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HiddenDropDown {
	@Test
	public void test() {
		
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.letskodeit.com/practice");
	driver.manage().window().maximize();
	/*
	 * driver.findElement(By.xpath("//input[@onclick=\"hideElement()\"]")).click();
	 * JavascriptExecutor jse = (JavascriptExecutor)driver; jse.
	 * executeScript("document.getElementById('displayed-text').value='Ganesh prince';"
	 * );
	 */
	driver.findElement(By.xpath("//input[@id=\"bmwcheck\"]")).click();
	driver.quit();
	}

}
