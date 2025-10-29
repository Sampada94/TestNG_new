package Annotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation1 {

	@BeforeSuite
	public void setup() {
		System.out.println("Setup");
	}
	@BeforeTest
	public void EnterURL() {
		System.out.println("Enter url");
	}
	
	@BeforeClass
	public void Launch_browser() {
	System.out.println("Launch browser");
		
	}
@BeforeMethod
public void Login() {
	System.out.println("Login into application");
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
public void Loguot1() {
	System.out.println("Logout from application1");
}
@AfterMethod
public void Loguot2() {
	System.out.println("Logout from application2");
}

@AfterClass
public void CloseBrowser() {
	System.out.println("Close the browser");
}

@AfterTest
public void Delet_cookies() {
	System.out.println("Delete cookies");
}



}
