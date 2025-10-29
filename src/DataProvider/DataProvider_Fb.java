package DataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class DataProvider_Fb {

	
	WebDriver driver;
	
	@Parameters("URL")
	@BeforeMethod
	public void SetUp(String URL) {
		
		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");
		driver=new ChromeDriver();
		driver.manage().window().maximize();

		driver.get(URL);
		
	}
	@Test(dataProvider="My data")
	public void Login(String User,String Pass) {
		WebElement Email=driver.findElement(By.xpath("//input[@name=\"email\"]"));
		Email.sendKeys(User);
		
		driver.findElement(By.xpath("//input[@name=\"pass\"]")).sendKeys(Pass);
		
		driver.findElement(By.xpath("//button[@name=\"login\"]")).click();
	}
	@DataProvider(name="My data")
	public Object[][] Data(){
		
		Object obj[][]=new Object[3][2];
		
		obj[0][0]="Samapada@gmail.com";
		obj[0][1]="12545";
		
		obj[1][0]="Sam@gmail.com";
		obj[1][1]="877451";
		
		obj[2][0]="ada@gmail.com";
		obj[2][1]="ada2345";
		
		return obj;
		

	}
}
