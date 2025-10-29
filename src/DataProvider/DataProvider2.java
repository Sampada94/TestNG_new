package DataProvider;

import org.testng.annotations.DataProvider;

public class DataProvider2 {

	@DataProvider(name= "Login")
	public Object[][] Logindata(){
		
		Object data[][]=new Object[3][2];
		
		data[0][0]=100;
		data[0][1]=200;
		
		data[1][0]=300;
		data[1][1]=400;
		
		data[2][0]=500;
		data[2][1]=600;
	
		return data;
		
	}
}
