package Test_NG;

import org.testng.annotations.*;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.AfterMethod;

public class softassertion {
  @Test
  public void hard_assertion() 
  {
	  String a="zabi";
      String b="jabi";
      
      SoftAssert sa=new SoftAssert();
      System.out.println("it is before soft assertion");
      sa.assertNotEquals(a,b);
      System.out.println("it is after soft assertion");
      sa.assertAll();
    		  
	  
  }
  @BeforeMethod
  public void beforeMethod() {
  
	  System.out.println("Learning soft Assertions");
  }
  
  
  @AfterMethod
  public void afterMethod() {
	  System.out.println("Learned soft Assertions");
  }

}
