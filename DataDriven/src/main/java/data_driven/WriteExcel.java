package data_driven;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteExcel {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub

		FileOutputStream file =new FileOutputStream("C:\\Users\\Venkatesh\\eclipse-workspace\\DataDriven\\TestData\\Test_write1_data.xlsx");
		
		XSSFWorkbook wb=new XSSFWorkbook();
		
		XSSFSheet sheet=wb.createSheet("write");
		
	System.out.println("How Many Rows  do you want in the File");
	
	Scanner sc =new Scanner(System.in);
	
	int rows=sc.nextInt();
	
	System.out.println("How Many columns  do you want in the File");
	
	Scanner sec =new Scanner(System.in);
	
	int coll=sec.nextInt();
	
	
	for(int i=0; i<=rows; i++)
	{
		XSSFRow rw=sheet.createRow(i);
		for(int j=0; j<coll; j++)
		{
			Scanner s =new Scanner(System.in);
			
			System.out.print("Enter cell value in Row "+ i +"and cell "+ j +": ");
			 String dd=s.nextLine();
			XSSFCell cell=rw.createCell(j);
			cell.setCellValue(dd);
			System.out.printf("%-20s",dd.toString());
		}
		System.out.println(" ");
	}
		wb.write(file);
		
		wb.close();
		file.close();
		
	}

}
