package com.tekpyramid.ninjahrm.createprojecttest;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;
import com.tekpyramid.ninjahrm.business.objectrepository.CreateProject;
import com.tekpyramid.ninjahrm.business.objectrepository.CreateProjectPlus;
import com.tekpyramid.ninjahrm.business.objectrepository.HomePage;
import com.tekpyramid.ninjahrm.generic.baseclassutility.BaseClass;

public class CreateProjectTest extends BaseClass {
	@Test
	public void createProject() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.getProjLink().click();
		CreateProjectPlus cpp = new CreateProjectPlus(driver);
		cpp.getCreateProjPlus().click();
		CreateProject cp = new CreateProject(driver);
		String projName = eLib.getDataFromExcel("Ninja", 1, 1) + jLib.getrandomNum();
		String projManager = eLib.getDataFromExcel("Ninja", 1, 2) + jLib.getrandomNum();
		String projStatus = eLib.getDataFromExcel("Ninja", 1, 3);
		cp.getProjNameEdit().sendKeys(projName);
		cp.getProjMangEdit().sendKeys(projManager);
		wLib.selectDD(cp.getProStatusDD(), projStatus);
		System.out.println(projStatus);
		cp.getAddProject().click();

	}

	@Test
	public void createProject1() {
		System.out.println("second method create project");
	}

}
