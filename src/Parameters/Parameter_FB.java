package Parameters;





import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter_FB {

	WebDriver driver;
	
	@Parameters({"Url"})
	@BeforeMethod
	public void SetUp(String Url) {
		
		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.get(Url);
		
	}
	@Parameters({"User","Pass"})
	@Test
	public void Login(String User,String Pass) {
		WebElement Email=driver.findElement(By.xpath("//input[@name=\"email\"]"));
		Email.sendKeys(User);
		
		driver.findElement(By.xpath("//input[@name=\"pass\"]")).sendKeys(Pass);
		
		driver.findElement(By.xpath("//button[@name=\"login\"]")).click();
	}
	@AfterMethod
	public void TearDown() throws InterruptedException {
	Thread.sleep(10000);
		driver.close();
	}
}
