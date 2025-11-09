package org.ictkerala.test.testcases;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestClass {

	@BeforeMethod
	
	public void beforeMeth()
	{
		System.out.println("Before Method");
	}
	
  @Test(priority=1)
  public void tc01() {
	  System.out.println("My TestCase01");
	  
  }
  @Test(priority=3)
  public void tc02() {
	  System.out.println("My TestCase02");
  }
  
  @Test(priority=2)
  public void tc03() {
	  System.out.println("My TestCase03");
  }
  
  @AfterMethod
  
  public void afterMeth()
  {
	  System.out.println("After Method");
  }
  
  @BeforeClass
  public void beforeclass()
  {
	  System.out.println("Before Class");
  }
  
  @AfterClass
  public void afterclass()
  {
	  System.out.println("After Class");
  }
  
  @BeforeTest
  public void beforetest()
  {
	  System.out.println("Before Test");
  }
  
  @AfterTest
  public void aftertest()
  {
	  System.out.println("After Test");
  }
}
