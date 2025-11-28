package practice;

import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class FetchingMultipleDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream fis = new FileInputStream("C:\\Users\\harik\\OneDrive\\Desktop\\TestData.xlsx");
//		Workbook wb =WorkbookFactory.create(fis);
//		Sheet s = wb.getSheet("Insects");
//		int lastRowNum = s.getLastRowNum();
//		DataFormatter df =new DataFormatter();
//		for(int i=1;i<=lastRowNum;i++)
//		{
//			Row r =s.getRow(i);
//			int lastCellNum=r.getLastCellNum();
//			for(int j=0;j<lastCellNum;j++)
//			{
//				Cell c =r.getCell(j);
//				String value = df.formatCellValue(c);
//				System.out.println(value+" ");
//			}
//			System.out.println();
//		}
		ExcelUtility eu = new ExcelUtility();
		ArrayList<String> value=eu.getMultipleCellDataFromExcel("Insects", 0, 0);
		System.out.println(value);
		
		
		
	}

}
