package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDriven_Class {
	public String readData(int row,int column ) throws IOException
	{
 
		String path ="C:\\Users\\GM\\OneDrive\\Desktop\\HRMS_EMP_Excel.xlsx";
        
		File read = new File(path);
 
		FileInputStream fis = new FileInputStream(read);
 
		XSSFWorkbook wb = new XSSFWorkbook(fis);
 
		XSSFSheet sheet = wb.getSheet("EMP_LOgin_Data_sheet");
 
		DataFormatter df = new DataFormatter();
 
		String reading = df.formatCellValue(sheet.getRow(row).getCell(column));
 
		return reading;
 
 
	}
 

}
