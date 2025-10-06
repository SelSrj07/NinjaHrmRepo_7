package com.tekpyramid.ninjahrm.business.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
		}
	@FindBy(name = "username")
	private WebElement userEdit;
	@FindBy(name = "password")
	private WebElement passwordEdit;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginBtn;
	public WebElement getUserEdit() {
		return userEdit;
	}
	public WebElement getPasswordEdit() {
		return passwordEdit;
	}
	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	
}
