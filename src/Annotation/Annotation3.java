package Annotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation3 {


	@BeforeSuite
	public void BeforeSuite() {
		System.out.println("BeforeSuite");
	}
	@BeforeTest
	public void BeforeTest() {
		System.out.println("BeforeTest ");
	}
	
	@BeforeClass
	public void BeforeClass() {
	System.out.println("BeforeClass");
		
	}
@BeforeMethod
public void Login() {
	System.out.println("BeforeMethod");
}
@Test
public void Title1() {
	System.out.println("Title 1");
}
@Test
public void Title2() {
	System.out.println("Title 2");
}
@AfterMethod
public void AfterMethod2() {
	System.out.println("AfterMethod");
}
@AfterClass
public void afterClass() {
	System.out.println("afterClass");
}
@AfterTest
public void AfterTest() {
	System.out.println("AfterTest ");
}
@org.testng.annotations.AfterSuite
public void AfterSuite() {
	System.out.println("AfterSuite ");
}
}
