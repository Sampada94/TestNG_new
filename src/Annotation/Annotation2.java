package Annotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class Annotation2 {

	WebDriver driver;
	
	@BeforeTest
	public void SetUp() {
		System.setProperty("webDriver.chrome.driver","C:\\chromedriver-win32");

		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

		@Test(priority=1)
		public void title() {
			String Title=driver.getTitle();
			System.out.println(Title);
			
			}
		@Test(priority=2)
		public void Logo() {
			boolean Logo=driver.findElement(By.xpath("//img[@alt=\"company-branding\"]")).isDisplayed();
			System.out.println(Logo);
		}
		@Test(priority=3)
		public void Username() {
		driver.findElement(By.xpath("//input[@placeholder=\"Username\"]")).sendKeys("Admin");
		}
		
		@Test(priority=4)
		public void Password() {
		driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("admin123");
		}
		
		@Test(priority=5)
		public void Login() {
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		}
		
		
		@AfterMethod
		public void logout() throws InterruptedException{
			
			Thread.sleep(5000);
	//		driver.close();
			
		}
		
		
		
		
		
		
		
		
		
		
		
}
