 package ddt_extra;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class getDataFromExcelFile {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
//		 1st Method but lengthy
//		FileInputStream fis = new FileInputStream("./src/test/resources/testScriptData.xlsx.xlsx");
//		
//		Workbook wb = WorkbookFactory.create(fis);
//		
//		Sheet sheet = wb.getSheet("Details");
//		
//	    Row row = sheet.getRow(6);
//	    Row row1 = sheet.getRow(6);
//
//	    
//	    Cell cell = row.getCell(0);
//	    Cell cell1 = row1.getCell(1);
//	    
//	    String value = cell.getStringCellValue();
//	    System.out.println(value);
//	    
//	    double value1 = cell1.getNumericCellValue();
//	    System.out.println(value1);
//	    
//		wb.close(); 
		
		
		FileInputStream fis = new FileInputStream("./src/test/resources/testScriptData.xlsx.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		
//		get the string value
		Cell cell = wb.getSheet("Details").getRow(6).getCell(0);
		String value = cell.getStringCellValue();
		System.out.println(value);
		

//		get the numeric value
		Cell cell1 = wb.getSheet("Details").getRow(6).getCell(1);
		Double value1 = cell1.getNumericCellValue();
		System.out.println(value1);
		
		
//		get the numeric value in String  
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
