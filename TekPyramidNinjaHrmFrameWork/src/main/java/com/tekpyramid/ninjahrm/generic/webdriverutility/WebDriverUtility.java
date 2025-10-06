package com.tekpyramid.ninjahrm.generic.webdriverutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	public void minimize(WebDriver driver) {
		driver.manage().window().minimize();
	}
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void getUrl(WebDriver driver,String url) {
		driver.get(url);
	}
	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
	}
	public void moveToElement(WebDriver driver,WebElement target) {
		Actions action = new Actions(driver);
		action.moveToElement(target).build().perform();
	}
	public void scrollByAmount(WebDriver driver,int x,int y) {
		Actions action = new Actions(driver);
		action.scrollByAmount(x, y).build().perform();
	}
	public void selectDD(WebElement target,String value) {
		Select sel = new Select(target);
		sel.selectByVisibleText(value);
	}
	public void selectDD(WebElement target,int index) {
		Select sel = new Select(target);
		sel.selectByIndex(index);
	}
	public void waitForElementPresent(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

}
