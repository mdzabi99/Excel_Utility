package Test_NG;

import org.testng.annotations.*;

public class class_testng
{
  
	@BeforeSuite
	void bs()
	{
		System.out.println("Before suit");
	}
	@BeforeTest
	void BT()
	{
		System.out.println("Before Test");
	}
	@BeforeClass
	void BC()
	{
		System.out.println("Before class");
	}
	
	
	@BeforeMethod
	void tq()
	{
		System.out.println("Before method");
	}
		@Test
		void Login()
		{
			  System.out.println("loging application"); 

			
		}
		
	
	@Test
	void Logout()
	{
		  System.out.println("logout application"); 

	}
	
	
	@AfterMethod
	void Avance_search()
	{
		System.out.println("After Method");
	}
	
	
	

	@AfterClass
	void AC()
	{
		System.out.println("After class");
	}
	
	
	
	
	@AfterTest
	void AT()
	{
		System.out.println("After Test");
	}
	@AfterSuite
	void As()
	{
		System.out.println("After suit");
	}
	
	
	
	
	
}
