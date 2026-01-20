package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver,this );
	}
	
	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement admin;
	
	public WebElement admin() {
		return admin;
	}

	
	@FindBy(xpath = "//span[@class=\"oxd-userdropdown-tab\"]")
	private WebElement profile_icon;
	
	public WebElement Profile_Icon() {
		return profile_icon;
	}
	
	
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logout;
	public WebElement logout() {
		return logout;
	}
}
