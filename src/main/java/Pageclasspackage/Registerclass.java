package Pageclasspackage;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;





public class Registerclass {
	
	WebDriver driver;
	
	@FindBy(xpath="//span[@class=\"account_toggle\"]") WebElement accounticon;
	@FindBy(xpath="//*[@class=\"account_register\"]") WebElement registerlink;
	@FindBy(id="password") WebElement enterpwd;
	
	@FindBy(id="RegisterForm-FirstName") WebElement firstName;
	@FindBy(id="RegisterForm-LastName") WebElement lastName;
	@FindBy(id="RegisterForm-email") WebElement Email;
	@FindBy(id="RegisterForm-password") WebElement pwd;
	@FindBy(xpath="//*[@id=\"create_customer\"]/button") WebElement createbtn;
	@FindBy(xpath="//*[@id=\"create_customer\"]/a") WebElement returnstore;
	@FindBy(xpath="//*[@class=\"account_register\"]") WebElement logoutlink;
	@FindBy(xpath="//div[@class=\"h-captcha\"]") WebElement captcha;
	
	public Registerclass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	public void verifyWebsitePwd(WebDriver driver) {
		enterpwd.sendKeys("demo");
		Actions act=new Actions(driver);
		act.sendKeys(Keys.ENTER).perform();
	}
	public void goToRegisterPage(WebDriver driver,ExtentTest test) throws InterruptedException {
		Actions acts=new Actions(driver);
		accounticon.click();
		Thread.sleep(1000);
		registerlink.click();
		acts.scrollToElement(returnstore).perform();
		String exp_url="https://jubilee-demo.myshopify.com/account/register";
		String act_url=driver.getCurrentUrl();
		if(exp_url.equalsIgnoreCase(act_url)) {
			test.log(Status.PASS, "Expected Register Url");
		}else {
			test.log(Status.FAIL, "Unexpected Register Url");
		}
		Thread.sleep(1000);
		
		
	}
	
	public void enterDatas(String firstname,String lastname,String email,String password,WebDriver driver) throws InterruptedException {
		firstName.sendKeys(firstname);
		lastName.sendKeys(lastname);
		Email.sendKeys(email);
		pwd.sendKeys(password);
		createbtn.click();
		
		
	}
	
	/*public void logout() throws InterruptedException {
		
		accounticon.click();
		Thread.sleep(1000);
		logoutlink.click();
	}*/

}
