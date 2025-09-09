package utility;

import java.io.*;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class UtilityClass 
{
          public static FileInputStream fi;
          public static FileOutputStream fo;
          public static XSSFWorkbook wb;
          public static XSSFSheet ws;
          public static XSSFRow row;
          public static XSSFCell cell;
          public static CellStyle style;
   
   public static int getRowCount(String file,int  sheet )    throws Exception
   {
	  
	   fi = new FileInputStream(file);
	   wb =new XSSFWorkbook(fi);
	   ws=wb.getSheetAt(sheet);
	   int rowcount=ws.getLastRowNum();
	   wb.close();
	   fi.close();
	   return rowcount;
   }
          
          
   
   public static int getCellCount(String file,int  sheet,int rownum)    throws Exception
   {
	  
	   fi = new FileInputStream(file);
	   wb =new XSSFWorkbook(fi);
	   ws=wb.getSheetAt(sheet);	  
	   int collcount=row.getLastCellNum();
	   wb.close();
	   fi.close();
	   return collcount;
   }
          
          
          
   public static String getCellData(String file,int  sheet ,int rownum,int collnum)    throws Exception
   {
	  
	   fi = new FileInputStream(file);
	   wb =new XSSFWorkbook(fi);
	   ws=wb.getSheetAt(sheet);
       row=ws.getRow(rownum);
       cell=row.getCell(collnum);
	   wb.close();
	   fi.close();
	   
	   String data;
	   try
	   {
		   //data=cell.toString();
		   DataFormatter format=new DataFormatter();
		   data=format.formatCellValue(cell);
		   
	   }
	   catch(Exception ee)
	   {
		   data="";
	   }
	   wb.close();  fi.close();
	   return data;
	   

	   
   }
            
          
   public static void setCellData(String file, int sheetIndex, int rownum, int colnum, String data) throws Exception {
	    FileInputStream fi = new FileInputStream(file);
	    XSSFWorkbook wb = new XSSFWorkbook(fi);
	    XSSFSheet sheet = wb.getSheetAt(sheetIndex);

	    XSSFRow row = sheet.getRow(rownum);
	    if (row == null) {
	        row = sheet.createRow(rownum); // Create row if not exists
	    }

	    XSSFCell cell = row.getCell(colnum);
	    if (cell == null) {
	        cell = row.createCell(colnum); // Create cell if not exists
	    }

	    cell.setCellValue(data); // Set your Pass/Fail text
	    fi.close();
	    FileOutputStream fo = new FileOutputStream(file);
	    wb.write(fo); // Write changes
	    wb.close();
	    
	    fo.close();
	}
    
          
                 
   
   
   public static void fillGreenColor(String file, int sheetIndex, int rownum, int colnum) throws Exception {
	    FileInputStream fis = new FileInputStream(file);
	    XSSFWorkbook wb = new XSSFWorkbook(fis);
	    XSSFSheet sheet = wb.getSheetAt(sheetIndex);

	    XSSFRow row = sheet.getRow(rownum);
	    if (row == null) {
	        row = sheet.createRow(rownum);
	    }

	    XSSFCell cell = row.getCell(colnum);
	    if (cell == null) {
	        cell = row.createCell(colnum);
	        cell.setCellValue(""); // optional: to ensure the cell exists
	    }

	    // Apply green background
	    CellStyle style = wb.createCellStyle();
	    style.setFillForegroundColor(IndexedColors.BRIGHT_GREEN.getIndex());
	    style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	    cell.setCellStyle(style);

	    fis.close();
	    FileOutputStream fos = new FileOutputStream(file);
	    wb.write(fos);
	    wb.close(); fos.close();
	}
        
public static void fillRedColor(String file, int sheetIndex, int rownum, int colnum) throws Exception {
    FileInputStream fis = new FileInputStream(file);
    XSSFWorkbook wb = new XSSFWorkbook(fis);
    XSSFSheet sheet = wb.getSheetAt(sheetIndex);

    XSSFRow row = sheet.getRow(rownum);
    if (row == null) {
        row = sheet.createRow(rownum);
    }

    XSSFCell cell = row.getCell(colnum);
    if (cell == null) {
        cell = row.createCell(colnum);
        cell.setCellValue(""); // optional default value
    }

    // Apply red background
    CellStyle style = wb.createCellStyle();
    style.setFillForegroundColor(IndexedColors.RED.getIndex());
    style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
    cell.setCellStyle(style);

    fis.close(); // close input first
    FileOutputStream fos = new FileOutputStream(file);
    wb.write(fos);
    wb.close(); fos.close();
}
     
          
          
          
          
          
          
          

}
