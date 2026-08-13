package com.instaProject;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class DP2 {

	WebDriver driver;
	
	@Test
	@DataProvider(name="dp")
	public Object[][] testData(){
		
         Object[][] data = new Object[5][1];
          
         data[0][0]= "sheos";
         data[1][0]= "watch";
         data[2][0]= "glasses";
         data[3][0]= "caps";
         data[4][0]= "bracelette";
        
         return data;
			
	}
	@Parameters("browser")
	@Test(dataProvider="dp")
	public void getdata(String data) {
		
	driver = new ChromeDriver();
		driver.get("https://www.amazon.in/gp/cart/view.html?ref_=nav_cart");
		driver.manage().window().maximize();
		WebElement search= driver.findElement(By.xpath("//input[@placeholder=\"Search Amazon.in\"]"));
		search.sendKeys(data);
		WebElement submit = driver.findElement(By.xpath("//input[@type=\"submit\" and @id=\"nav-search-submit-button\"]"));		
		submit.click();
		driver.quit();
	}
}
