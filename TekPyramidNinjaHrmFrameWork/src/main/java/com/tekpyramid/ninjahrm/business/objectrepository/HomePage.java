package com.tekpyramid.ninjahrm.business.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText = "Projects")
	private WebElement projLink;
	@FindBy(linkText = "Employees")
	private WebElement employLink;
	@FindBy(xpath = "//*[local-name()='svg' and @class='svg-inline--fa fa-right-from-bracket ']")
	private WebElement logoutBtn;
	@FindBy(linkText = "Dashboard")
	private WebElement dashboardLink;
	@FindBy(linkText = "Home")
	private WebElement homeLink;
	public WebElement getProjLink() {
		return projLink;
	}
	public WebElement getEmployLink() {
		return employLink;
	}
	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	public WebElement getDashboardLink() {
		return dashboardLink;
	}
	public WebElement getHomeLink() {
		return homeLink;
	}
	

}
