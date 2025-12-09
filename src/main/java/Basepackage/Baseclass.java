package Basepackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Baseclass {
	
	public static WebDriver driver;
	String Url="https://jubilee-demo.myshopify.com/";
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	@BeforeTest
	public void browserLaunch() {
		
		reporter=new ExtentSparkReporter("C:\\Automation\\Selenium\\Eclipse\\JublieeJewellery\\Reports");
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("HostName", "localhost");
		extent.setSystemInfo("os", "Windows11");
		extent.setSystemInfo("Testername", "Anu");
		extent.setSystemInfo("Browser", "Chrome");
		
		driver=new ChromeDriver();
		//driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get(Url);
	}
	
	@AfterTest
	public void tearDown() {
		extent.flush();
		//driver.quit();
	}
	
	protected String screenshotMethod(WebDriver driver, String screenshotname) throws IOException{
		// TODO Auto-generated method stub
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		
		String destination = ".//Reports//screenshot//"+screenshotname+ ".png";
		File dest=new File(destination);
		//dest.getParentFile().mkdirs();//create directory if missing
		FileHandler.copy(src, dest);
		
		return dest.getAbsolutePath();
	}

}
