package com.instaProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DPC {

	
	WebDriver driver;
	@Test(dataProvider="darling")
	public void searchTest(String data) {
		
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/gp/cart/view.html?ref_=nav_cart");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]")).sendKeys(data);
		driver.findElement(By.xpath("//input[@id=\"nav-search-submit-button\"]")).click();
			
	}
	
	@DataProvider(name="darling")
	public Object[][] data(){
		
		Object[][] data = new Object[3][1];
		data[0][0] = "caps";
		data[1][0] = "bat";
		data[2][0] = "ball";
	
		return data;
		
	}

/*	 public Object[] getData() {   // ✅ single dimension
			
			 * return new Object[] { "iphone",
			 * 
			 * };
			 
		Object[] getData= new Object[]{"iphone"};
		return getData;
	
	}
	*/
}
