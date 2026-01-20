package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {
   public Admin(WebDriver driver) {
	   PageFactory.initElements(driver, this);
   }
   
   
   @FindBy(xpath = "//i[@class=\"oxd-icon bi-plus oxd-button-icon\"]")
   private WebElement Add;
   
   public WebElement Add() {
	   return Add;
   }
   
   
  @FindBy(xpath = "(//div[@class=\"oxd-select-text-input\"])[1]")
   private  WebElement Userrole;
   
   public WebElement Userrole() {
	   return Userrole;
	   
   }
   
   @FindBy(xpath = "(//div[@class=\"oxd-select-text-input\"])[2]")
   private WebElement status;
   
   public WebElement Status() {
	   return status;
   }
   
   
   @FindBy(xpath = "(//input[@type=\"password\"])[1]")
   private WebElement password;
   
   public WebElement Password() {
	   return password;
   }
   
   
   @FindBy(xpath = "(//input[@type=\"password\"])[2]")
   private WebElement confirmpassword;
   
   public WebElement ConfirmPassword() {
	   return confirmpassword;
   }
   
   @FindBy(xpath = "//input[@placeholder=\"Type for hints...\"]")
   private WebElement employeename;
   
   public WebElement Employee_Name() {
	   return employeename;
   }
   
   @FindBy(xpath = "(//input[@class=\"oxd-input oxd-input--active\"])[2]")
   private WebElement username;
   
   public WebElement Username() {
	   return username;
   }
   
   
   @FindBy(xpath = "//button[text()=\" Save \"]")
   private WebElement save;
   
   public WebElement Save() {
	   return save;
   }
   
   
}
