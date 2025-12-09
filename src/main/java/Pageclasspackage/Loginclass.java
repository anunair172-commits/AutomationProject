package Pageclasspackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Loginclass {
	
	WebDriver driver;
	
	@FindBy(xpath="//span[@class=\"account_toggle\"]") WebElement accounticon;
	
	@FindBy(xpath="//*[@class=\"account_login\"]") WebElement loginlink;
	@FindBy(id="CustomerEmail") WebElement Email;
	@FindBy(id="CustomerPassword") WebElement Password;
	@FindBy(xpath="//*[@id=\"customer_login\"]/button") WebElement signinbtn;

	
	
	public Loginclass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	public void logout(WebDriver driver,ExtentTest test) {
		accounticon.click();
		loginlink.click();
		String exp_url="https://jubilee-demo.myshopify.com/account/login";
		String act_url=driver.getCurrentUrl();
		if(exp_url.equalsIgnoreCase(act_url)) {
			test.log(Status.PASS, "Expected Login Url");
		}else {
			test.log(Status.FAIL, "Unexpected Login Url");
		}
		
	}
	
	public void login(String email, String password) throws InterruptedException {
		Email.sendKeys(email);
		Password.sendKeys(password);
		signinbtn.click();
	}
	

}
