package DataProvider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider3 {

	@Test(dataProvider="MyData")
	public void Addmission(String Username,String Password) {
		System.out.println(Username);
		System.out.println(Password);
	}
	@DataProvider(name="MyData")
	public String[][] getdata() {
		
		String obj[][]= {{"User1","Pass1"},{"User2","Pass2"},{"User3","Pass3"}};
		
		return obj;
	}
	
}
