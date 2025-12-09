package Testpackage;

import org.testng.annotations.Test;

import Basepackage.Baseclass;
import Pageclasspackage.Loginclass;
import Pageclasspackage.Registerclass;
import Utilpackage.Excelutil;

public class LoginTestclass extends Baseclass {
	
	@Test
	public void verifyLogin() throws InterruptedException {
		//Registerclass rc=new Registerclass(driver);
		//rc.verifyWebsitePwd(driver);	
		test=extent.createTest("Login Test");
		Loginclass lc=new Loginclass(driver);
		lc.logout(driver,test);
		
		String xl="C:\\Users\\anuna\\Downloads\\jubileeJewelleryStore.xlsx";
		String sheet="Sheet1";
		int rowcount=Excelutil.getRowCount(xl, sheet);
		for(int i=1;i<=rowcount;i++) {
			String email=Excelutil.getCellValue(xl, sheet, i, 0);
			System.out.println("email: "+email);
			
			String password=Excelutil.getCellValue(xl, sheet, i, 1);
			System.out.println("password: "+password);
			
			lc.login(email, password);
			driver.get("https://jubilee-demo.myshopify.com/");
		}
		
		
		
	}

}
