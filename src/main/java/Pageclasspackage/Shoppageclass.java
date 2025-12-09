package Pageclasspackage;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Shoppageclass {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"Details-HeaderMenu-2\"]/span") WebElement shopmenu;
	@FindBy(xpath="//*[@id=\"MegaMenu-Content-2\"]/ul/li[1]/ul/li[1]") WebElement menuring;
	@FindBy(xpath="//*[@class=\"card__heading h5\"]/a") List<WebElement> productnames;
	@FindBy(xpath="//*[@id=\"CardLink-template--18170413187241__product-grid-8369253810345\"]") WebElement product1;
	@FindBy(xpath="//*[@id=\"ProductSubmitButton-template--18170413711529__main\"]") WebElement addtocart;
	@FindBy(id="CartDrawer-Checkout") WebElement checkout;
	
	@FindBy(xpath="//*[@id=\"email\"]") WebElement email;
	@FindBy(name="firstName") WebElement Delfirstname;
	@FindBy(name="lastName") WebElement Dellastname;
	@FindBy(name="address1") WebElement Deladdress;
	@FindBy(name="address2") WebElement Delappartment;
	@FindBy(name="city") WebElement Delcity;
	@FindBy(xpath="//select[@id=\"Select1\"]") WebElement Delstate;
	@FindBy(name="postalCode") WebElement Delpincode;
	
	@FindBy(xpath="//div[@id=\"number\"]") WebElement cardnumber;
	@FindBy(xpath="//div[@id=\"expiry\"]") WebElement erydate;
	@FindBy(xpath="//div[@id=\"verification_value\"]") WebElement security;
	@FindBy(name="name") WebElement cardname;
	@FindBy(name="countryCode") WebElement selectcountry;
	@FindBy(id="TextField5") WebElement shipfirstname;
	@FindBy(id="TextField6") WebElement shiplastname;
	@FindBy(id="billing-address1") WebElement shipaddress;
	@FindBy(id="TextField7") WebElement shipappartment;
	@FindBy(id="TextField8") WebElement shipcity;
	@FindBy(id="Select3") WebElement selectstate;
	@FindBy(id="TextField9") WebElement shippincode;
	@FindBy(xpath="//*[@id=\"directPaymentMethodDetails\"]/div/div/div[2]/div[1]/div") WebElement checkbox;
	@FindBy(xpath="//*[@id=\"checkout-pay-button\"]") WebElement paynowbtn;

	

	public Shoppageclass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	
	public void gotoShop(WebDriver driver,ExtentTest test) throws InterruptedException {
		Actions act= new Actions(driver);
		act.moveToElement(shopmenu).perform();
		Thread.sleep(1000);
		menuring.click();
		String exp_url="https://jubilee-demo.myshopify.com/collections/diamond-ring";
		String act_url=driver.getCurrentUrl();
		if(exp_url.equalsIgnoreCase(act_url)) {
			test.log(Status.PASS, "Expected product Url");
		}else {
			test.log(Status.FAIL, "Unexpected product Url");
		}
	}
	
	public void productDetails(WebDriver driver, ExtentTest test) throws InterruptedException {
		int size=productnames.size();
		System.out.println("No of products: "+size);
		
		for(WebElement productname:productnames) {
			System.out.println("ProductName: "+productname.getText());
		}
		
		product1.click();
		Thread.sleep(1000);
		addtocart.click();
		Thread.sleep(1000);
		checkout.click();
		Thread.sleep(1000);
		String exp_url="https://jubilee-demo.myshopify.com/checkouts/cn/hWN5ozXL6gTXvVpf3lF3vdq5/en-us?_r=AQAB5_0Ne67XB7Q5TxkT2hQzxbiLtdg_BHSQ8tVF3LYSBvc";
		String act_url=driver.getCurrentUrl();
		
		
		
	}
	
	
	public void enterBillingDetails(String Email,String delfirstname,String dellastname,String deladdress, String delapp,String delcity,String delpincode
			) throws InterruptedException {
		
		email.sendKeys(Email);
		Delfirstname.sendKeys(delfirstname);
		Dellastname.sendKeys(dellastname);
		Deladdress.sendKeys(deladdress);
		Delappartment.sendKeys(delapp);
		Delcity.sendKeys(delcity);
		Delpincode.sendKeys(delpincode);
		
		Thread.sleep(1000);
		
		
	}
	
	public void paymentDetails(String cardNum,String expiry,String Security,String cardName,WebDriver driver) throws InterruptedException, IOException {
		cardnumber.sendKeys(cardNum);
		erydate.sendKeys(expiry);
		security.sendKeys(Security);
		cardname.sendKeys(cardName);
		
		Thread.sleep(1000);
		File screenshotPath=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("./screenshot//element.png");
		FileHandler.copy(screenshotPath, dest);

	}
	
	public void shippingDetails(String firstName,String lastName,String shipAdd,String shipApp,String shipCity,
			String shipPincode, WebDriver driver) throws InterruptedException, IOException {
		checkbox.click();
		Thread.sleep(1000);
		shipfirstname.sendKeys(firstName);
		shiplastname.sendKeys(lastName);
		shipaddress.sendKeys(shipAdd);
		shipappartment.sendKeys(shipApp);
		shipcity.sendKeys(shipCity);
		
		
		shippincode.sendKeys(shipPincode);	
		
	}
	
	public void dropdownselect() throws InterruptedException {
		
		Select dropdown1=new Select(Delstate);
		dropdown1.selectByValue("AK");
		
		Select dropdown2=new Select(selectcountry);
		dropdown2.selectByVisibleText("India");
		
		
		Select dropdown3=new Select(selectstate);
		dropdown3.selectByVisibleText("Kerala");
	}

}
