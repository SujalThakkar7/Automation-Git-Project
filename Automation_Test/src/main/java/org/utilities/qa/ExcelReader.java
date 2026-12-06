package org.utilities.qa;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {
	
	public static Object[][] getTestData(String perticularSheet) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream(new File("C:\\Users\\sujal\\eclipse-workspace\\Automation_Test\\TestData\\TestData.xlsx"));
		System.out.println("I am inside the method");
		Workbook book = WorkbookFactory.create(fis);
		Sheet sheet= book.getSheet(perticularSheet);
		
		int noOfRow = sheet.getLastRowNum();
		int noOfColumn = sheet.getRow(0).getLastCellNum();
		System.out.println(noOfRow);
		System.out.println(noOfColumn);
		
		Object[][] obj=new Object[noOfRow][noOfColumn];
		
		for (int i = 0; i < noOfRow; i++) {
			for (int j = 0; j < noOfColumn; j++) {
				
				obj[i][j] = sheet.getRow(i + 1).getCell(j).toString();
			}
		}
		
		return obj;
	}

}
