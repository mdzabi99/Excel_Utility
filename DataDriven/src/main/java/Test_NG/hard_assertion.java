package Test_NG;

import org.testng.Assert;
import org.testng.annotations.*;

public class hard_assertion 
{

	@BeforeMethod
	void softasert()
	{
		System.out.println("Learning heard Assertions");
	}
	@Test
	void test()
	{
	      String a="zabi";
	      String b="jabi";
	      
	      Assert.assertNotEquals(a, b);
	      
	      System.out.println("it is heard assertion");
	      
	      
	}
	@AfterMethod
	void soft_asert()
	{
		System.out.println("Learned heard Assertions");
	}
}
