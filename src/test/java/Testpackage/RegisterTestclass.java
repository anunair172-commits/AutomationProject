package Testpackage;

import org.testng.annotations.Test;

import Basepackage.Baseclass;
import Pageclasspackage.Registerclass;
import Utilpackage.Excelutil;

public class RegisterTestclass extends Baseclass {
	
	@Test
	public void createAccount() throws InterruptedException {
		test=extent.createTest("Register Test");
		Registerclass rc=new Registerclass(driver);
		String xl="C:\\Users\\anuna\\Downloads\\jubileeJewelleryStore.xlsx";
		String sheet="Sheet2";
		int rowcount=Excelutil.getRowCount(xl, sheet);
		System.out.println("Row Count: "+rowcount);
		rc.verifyWebsitePwd(driver);
		rc.goToRegisterPage(driver,test);
		
		for(int i=1;i<=rowcount;i++) {
			
			String firstname=Excelutil.getCellValue(xl, sheet, i, 0);
			System.out.println("firstname: "+firstname);
			
			String lastname=Excelutil.getCellValue(xl, sheet, i, 1);
			System.out.println("lastname: "+lastname);
			
			String email=Excelutil.getCellValue(xl, sheet, i, 2);
			System.out.println("Email: "+email);
			
			String password=Excelutil.getCellValue(xl, sheet, i, 3);
			System.out.println("password: "+password);
			rc.enterDatas(firstname,lastname,email,password,driver);
			Thread.sleep(2000);
			driver.get("https://jubilee-demo.myshopify.com/");
		}
		
		
		
	}

}
