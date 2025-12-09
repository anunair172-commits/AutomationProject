package Testpackage;

import java.io.IOException;

import org.testng.annotations.Test;

import Basepackage.Baseclass;
import Pageclasspackage.Registerclass;
import Pageclasspackage.Shoppageclass;
import Utilpackage.Excelutil;

public class ShopTestclass extends Baseclass {

	@Test
	public void verifyShopPage() throws InterruptedException, IOException {
		test=extent.createTest("Productpage Test");
		//Registerclass rc=new Registerclass(driver);
		//rc.verifyWebsitePwd(driver);
		
		Shoppageclass spc=new Shoppageclass(driver);
		spc.gotoShop(driver,test);
		spc.productDetails(driver,test);
		
		String xl="C:\\Users\\anuna\\Downloads\\jubileeJewelleryStore.xlsx";
		String sheet="Sheet3";
		int rowcount=Excelutil.getRowCount(xl, sheet);
		for(int i=1;i<=rowcount;i++) {
			
			String Email=Excelutil.getCellValue(xl, sheet, i, 0);
			System.out.println(Email);
			String delfirstname=Excelutil.getCellValue(xl, sheet, i, 1);
			System.out.println(delfirstname);
			String dellastname=Excelutil.getCellValue(xl, sheet, i, 2);
			String deladdress=Excelutil.getCellValue(xl, sheet, i, 3);
			String delapp=Excelutil.getCellValue(xl, sheet, i, 4);
			String delcity=Excelutil.getCellValue(xl, sheet, i, 5);
			String delpincode=Excelutil.getCellValue(xl, sheet, i, 6);
			String cardNum=Excelutil.getCellValue(xl, sheet, i, 7);
			String expiry=Excelutil.getCellValue(xl, sheet, i, 8);
			String Security=Excelutil.getCellValue(xl, sheet, i, 9);
			String cardName=Excelutil.getCellValue(xl, sheet, i, 10);
					
			String firstName=Excelutil.getCellValue(xl, sheet, i, 11);
			String lastName=Excelutil.getCellValue(xl, sheet, i, 12);
			String shipAdd=Excelutil.getCellValue(xl, sheet, i, 13);
			String shipApp=Excelutil.getCellValue(xl, sheet, i, 14);
			String shipCity=Excelutil.getCellValue(xl, sheet, i, 15);
			String shipPincode=Excelutil.getCellValue(xl, sheet, i, 16);
			

			
			spc.enterBillingDetails(Email, delfirstname, dellastname, deladdress, delapp, delcity, delpincode);
			spc.paymentDetails(cardNum, expiry, Security, cardName,driver);
			//Thread.sleep(2000);
			driver.get("https://jubilee-demo.myshopify.com/collections/all");
			//spc.shippingDetails(firstName, lastName, shipAdd, shipApp, shipCity, shipPincode,driver);
		}
		spc.dropdownselect();
		
	}
}
