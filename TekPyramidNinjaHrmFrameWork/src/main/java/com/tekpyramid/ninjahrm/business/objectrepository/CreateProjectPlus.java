package com.tekpyramid.ninjahrm.business.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateProjectPlus {
	WebDriver driver;
	public CreateProjectPlus(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//button[@class='btn btn-success']")
	private WebElement createProjPlus;
	public WebElement getCreateProjPlus() {
		return createProjPlus;
	}

}
