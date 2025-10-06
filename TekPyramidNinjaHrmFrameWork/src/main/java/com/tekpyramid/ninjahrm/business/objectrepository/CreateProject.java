package com.tekpyramid.ninjahrm.business.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateProject {
	WebDriver driver;
	public CreateProject(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name = "projectName")
	private WebElement projNameEdit;
	@FindBy(name = "createdBy")
	private WebElement projMangEdit;
	@FindBy(xpath = "//label[@class='col-form-label']/following-sibling::select")
	private WebElement proStatusDD;
	@FindBy(xpath = "//input[@class='btn btn-success']")
	private WebElement addProject;
	public WebElement getProjNameEdit() {
		return projNameEdit;
	}
	public WebElement getProjMangEdit() {
		return projMangEdit;
	}
	public WebElement getProStatusDD() {
		return proStatusDD;
	}
	public WebElement getAddProject() {
		return addProject;
	}
	

}
