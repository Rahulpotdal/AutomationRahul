package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {

	public  Login(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "username")
	private WebElement username;
	
	public WebElement username() {
		return username;
	}
	
	@FindBy(name = "passwords")
	private WebElement password;
	
	public WebElement password() {
		return password;
	}
	
	
	@FindBy(css = "//button[@type='submit']")
	private WebElement Loginbutton;
	
	public WebElement Loginbutton() {
		return Loginbutton;
	}
	
}
