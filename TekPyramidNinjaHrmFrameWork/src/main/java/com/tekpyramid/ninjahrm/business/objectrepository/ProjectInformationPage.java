package com.tekpyramid.ninjahrm.business.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectInformationPage {
	WebDriver driver;
	public ProjectInformationPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//div[@class='Toastify__toast-body']")
	private WebElement projHeader;
	@FindBy(xpath = "//input[@class='form-control' and @placeholder='Search by Project Name']")
	private WebElement searchProjEdit;
	public WebElement getProjHeader() {
		return projHeader;
	}
	public WebElement getSearchProjEdit() {
		return searchProjEdit;
	}

}
