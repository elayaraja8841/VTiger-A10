package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		String sheet ="Trees";
//		FileInputStream fis = new FileInputStream("C:\\Users\\harik\\OneDrive\\Desktop\\TestData.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Cell c =wb.getSheet(sheet).createRow(2).createCell(2);
//		c.setCellValue("Apple Tree");
//		FileOutputStream fos =new FileOutputStream("C:\\Users\\harik\\OneDrive\\Desktop\\TestData.xlsx");
//		wb.write(fos);
		ExcelUtility eu = new ExcelUtility();
		eu.writeDataToExcel("wild Animal", 0, 0, "Tiger");
		
	}

}
