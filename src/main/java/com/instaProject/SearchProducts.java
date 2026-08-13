package com.instaProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchProducts {
	
	WebDriver driver;
	public SearchProducts(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//input[@name=\"username\"]")
	WebElement username;
	
	@FindBy(xpath="//input[@name=\"password\"]")
	WebElement password;
	
	@FindBy(xpath="//button[@type=\"submit\"]")
	WebElement login;
	
	public void enterUserName(String userr) {
		username.sendKeys(userr);
	}
    public void enterPassword(String pass) {
    	password.sendKeys(pass);
    }
    public void loginn() {
    	login.click();
    }
	

}
