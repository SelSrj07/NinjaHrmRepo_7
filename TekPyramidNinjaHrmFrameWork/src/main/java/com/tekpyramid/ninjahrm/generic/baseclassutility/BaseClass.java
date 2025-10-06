package com.tekpyramid.ninjahrm.generic.baseclassutility;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.tekpyramid.ninjahrm.business.objectrepository.HomePage;
import com.tekpyramid.ninjahrm.business.objectrepository.LoginPage;
import com.tekpyramid.ninjahrm.generic.webdriverutility.JavaUtility;
import com.tekpyramid.ninjahrm.generic.webdriverutility.WebDriverUtility;
import com.tekpyramid.ninjahrm.genericutility.ExcelUtility;
import com.tekpyramid.ninjahrm.genericutility.FileUtility;

public class BaseClass {
	public WebDriver driver = null;
	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	public WebDriverUtility wLib = new WebDriverUtility();

	@BeforeSuite
	public void configBS() {
		System.out.println("Connect to database");
	}

	@BeforeClass
	public void configBC() throws IOException {
		String BROWSER = fLib.getDataFromProperties("browser");
		String URL = fLib.getDataFromProperties("url");
		final Map<String, Object> chromePrefs = new HashMap<>();
		chromePrefs.put("credentials_enable_service", false);
		chromePrefs.put("profile.password_manager_enabled", false);
		chromePrefs.put("profile.password_manager_leak_detection", false); // <======== This is the important one
		final ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.setExperimentalOption("prefs", chromePrefs);
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver(chromeOptions);
		} else {
			driver = new FirefoxDriver();
		}
		wLib.maximize(driver);
		wLib.getUrl(driver, URL);
		wLib.waitForPageToLoad(driver);

	}

	@BeforeMethod
	public void configBM() throws IOException {
		String USERNAME = fLib.getDataFromProperties("username");
		String PASSWORD = fLib.getDataFromProperties("password");
		LoginPage lp = new LoginPage(driver);
		lp.getUserEdit().sendKeys(USERNAME);
		lp.getPasswordEdit().sendKeys(PASSWORD);
		lp.getLoginBtn().click();

	}

	@AfterMethod
	public void configAM() {
		System.out.println("Logout");
		HomePage hp = new HomePage(driver);
		wLib.waitForElementPresent(driver, hp.getLogoutBtn());
		driver.navigate().refresh();
		hp.getLogoutBtn().click();
		
		
	}

	@AfterClass
	public void configAc() {
		System.out.println("close the browser");
	}

	@AfterSuite
	public void congigAS() {
		System.out.println("close data base connection");
	}

}
