package Paralle_testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Parallel2 {

	@Test
	public void Test1() {
		
		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");
    	WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		
	}
	
	@Test
	public void Test2() {
		
		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");
    	WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://byjus.com/");
		
	}
}
