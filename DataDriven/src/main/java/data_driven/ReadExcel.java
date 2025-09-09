package data_driven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

	public static void main(String[] args) throws Exception {


		FileInputStream file=new FileInputStream("C:\\Users\\Venkatesh\\eclipse-workspace\\DataDriven\\TestData\\Test_data.xlsx");
		
		XSSFWorkbook wb=new XSSFWorkbook(file);
		
		XSSFSheet sheet=wb.getSheetAt(0);
		
		
		int row=sheet.getLastRowNum();
		int col=sheet.getRow(0).getLastCellNum();
		
		for (int i=0; i<=row; i++)
		{
			XSSFRow rw=sheet.getRow(i);
			for (int j=0; j<col; j++)
			{
				XSSFCell cell=rw.getCell(j);
				System.out.printf("%-20s" , cell.toString() );
			}
			System.out.println(" ");
		}
		wb.close();
		file.close();
				
		System.out.println("File is successfully Readed ");
	}

}
