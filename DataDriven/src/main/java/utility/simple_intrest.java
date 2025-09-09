package utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class simple_intrest 

{
public static void main(String[] args) throws Exception {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.cssSelector("#wzrk-cancel")).click(); //popup
//	String path =System.getProperty("user.dir")+"\\TestData\\Demo2.xlsx";
	String path="C:\\Users\\Venkatesh\\eclipse-workspace\\DataDriven\\TestData\\Demo1.xlsx";
	int rows=UtilityClass.getRowCount(path, 0);
	int sheet=0;
	//reading data from excel
	for(int i=1; i<=rows; i++)
	{
		String pirn=UtilityClass.getCellData(path, sheet, i, sheet);
	

		String interest=UtilityClass.getCellData(path, sheet, i, sheet+1);


		String period=UtilityClass.getCellData(path, sheet, i, sheet+2);


		String Durations=UtilityClass.getCellData(path, sheet, i, sheet+3);
	
		String Freq=UtilityClass.getCellData(path, sheet, i, sheet+4);

		String Maturity =UtilityClass.getCellData(path, sheet, i, sheet+5);

		String Exp =UtilityClass.getCellData(path, sheet, i, sheet+6);
		
		
		//passing the data to the application
		
		
	WebElement princial=	driver.findElement(By.cssSelector("#principal"));
	WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
	mywait.until(ExpectedConditions.visibilityOf(princial));
	princial.sendKeys(pirn);
	
		
		
		driver.findElement(By.cssSelector("#interest")).sendKeys(interest);
		
		driver.findElement(By.cssSelector("#tenure")).sendKeys(period);
		
          
	WebElement	ten=driver.findElement(By.cssSelector("#tenurePeriod"));

		Select sc=new Select(ten);
		
		sc.selectByVisibleText(Durations);
		
		WebElement	free=driver.findElement(By.cssSelector("#frequency"));

		Select sec=new Select(free);
		
		sec.selectByVisibleText(Freq);
		
		driver.findElement(By.xpath("(//div/a/img[@alt=''])[1]")).click();
		
		String actual=driver.findElement(By.xpath("//span/strong")).getText();
		//validation
		
		if(Double.parseDouble(Maturity) == Double.parseDouble(actual))
		{
			
			System.out.println("Test Case Passed");
			
		     UtilityClass.setCellData(path, sheet, i, sheet+7,"Pass");
		    UtilityClass.fillGreenColor(path, sheet, i, sheet+7);
		}
		else
		{
			
			System.out.println("Test Case Fail");
			UtilityClass.setCellData(path, sheet, i, sheet+7, "Fail");
			UtilityClass.fillRedColor(path, sheet, i, sheet+7);


		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a/img[@class='PL5']")).click(); //clear
		
		
	}
	
	
	driver.quit();
	
	
	
	
}
	
	
	
	
}
