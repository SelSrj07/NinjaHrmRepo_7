package com.tekpyramid.ninjahrm.genericutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String sheetName, int rowNum, int celNum)
			throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/TestData/NinjaTest.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sht = wb.getSheet(sheetName);
		Row row = sht.getRow(rowNum);
		Cell cel = row.getCell(celNum);
		String data = cel.toString();
		wb.close();
		return data;

	}
	public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {
		 FileInputStream fis = new FileInputStream("./src/test/resources/TestData/NinjaTest.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		 int rowCount = wb.getSheet(sheetName).getLastRowNum();
		 wb.close();
		 return rowCount;
	}

	public void writeDataBackToExcel(String sheetName, String value, int rowNum, int celNum)
			throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/TestData/NinjaTest.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sht = wb.getSheet(sheetName);
		Row row = sht.getRow(rowNum);
		Cell cel = row.createCell(celNum, CellType.STRING);
		cel.setCellValue(value);
		FileOutputStream fos = new FileOutputStream("./src/test/resources/TestData/NinjaTest.xlsx");
		wb.write(fos);
		wb.close();
	}

}
