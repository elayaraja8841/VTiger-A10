package practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream fis = new FileInputStream("C:\\Users\\harik\\OneDrive\\Desktop\\TestData.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Animal");
//		Row r=sh.getRow(4);
//		Cell c =r.getCell(1);
//		String value = c.getStringCellValue();
//		DataFormatter df = new DataFormatter();
//		String value =df.formatCellValue(c);
		ExcelUtility eu = new ExcelUtility();
		String value =eu.getSingleCellDataFromExcel("Animal", 0, 0);
		String value1 =eu.getSingleCellDataFromExcel("Fish", 0, 0);
		System.out.println(value);
		System.out.println(value1);
	}

}
