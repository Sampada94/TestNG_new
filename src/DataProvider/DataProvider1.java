package DataProvider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {

	@Test(dataProvider="MyData")
	public void Addmission(String Username,String Password) {
		System.out.println(Username);
		System.out.println(Password);
	}
	@DataProvider(name="MyData")
	public Object[][] getdata() {
		
		Object obj[][]=new Object[5][2];
		
		obj[0][0]="Sampada1";
		obj[0][1]="Akshay1";
		
		obj[1][0]="Sampada2";
		obj[1][1]="Akshay2";
		
		obj[2][0]="Sampada3";
		obj[2][1]="Akshay3";
		
		obj[3][0]="Sampada4";
		obj[3][1]="Akshay4";
		
		obj[4][0]="Sampada5";
		obj[4][1]="Akshay5";
		
		return obj;
	}
	@Test(dataProvider="Login"  , dataProviderClass=DataProvider2.class)
	public void faculty(int A,int B) {
		System.out.println(A);
		System.out.println(B);
	}
}
