package TestPackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.google.common.io.Files;

import Pages.checkout;
import Pages.dashboard;
import Pages.loginpage;

public class Baseclass 
{
	public WebDriver w ;
	public dashboard d ;
	public checkout c;
	public loginpage l;

	@BeforeMethod
	public void initalize() throws Exception
	{
		FileInputStream fis = new FileInputStream("./Data/config.properties");
		Properties p = new Properties();
		p.load(fis);
		String browser = p.getProperty("browser");
		String mode = p.getProperty("mode");
		String env = p.getProperty("env");  // gives me info about where to run local or remote
		
		if(env.equalsIgnoreCase("remote"))  //local
		{
			DesiredCapabilities cap = new DesiredCapabilities();
			cap.setBrowserName(browser);
			cap.getBrowserVersion();
			
			URL url = new URL("http://localhost:4444/wd/hub"); //http://localhost:4444/ui/ 
			w = new RemoteWebDriver(url, cap);
			
		}
		else 
		{
			if(browser.equalsIgnoreCase("chrome"))
			{
				ChromeOptions op = new ChromeOptions();
				op.addArguments("--incognito");
				if(mode.equalsIgnoreCase("headless"))
				{
					op.addArguments("headless");
				}
				w= new ChromeDriver(op);
			}
			
			if(browser.equalsIgnoreCase("edge"))
			{
				EdgeOptions op = new EdgeOptions();
				op.addArguments("inprivate");
				if(mode.equalsIgnoreCase("headless"))
				{
					op.addArguments("headless");
				}
				w= new EdgeDriver(op);
			}
		}
		
		w.manage().window().maximize();
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		w.manage().deleteAllCookies();
		
		d = new dashboard(w); // object of dashboard
		c = new checkout(w) ;
		l = new loginpage(w);
		
	}
	
	public void openURL(String url)
	{
		w.get(url);
	}
	
	
	public  String exceldatRead(String xlpath,int sheetindex) throws Exception
	{
		FileInputStream fis = new FileInputStream(xlpath);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh = wb.getSheetAt(sheetindex);
		int rowcount = sh.getLastRowNum();
		
		String veglist ="";
		for(int i =0;i<rowcount;i++)
		{
			XSSFRow row = sh.getRow(i+1);
			XSSFCell veg = row.getCell(0);
			String vegitablename = veg.getStringCellValue(); // brocloli ,beans,cucumber, pumpink
		
			veglist =veglist+ vegitablename+ ",";  // veglist = ""+ brocolli ,--> veglist = brocoli, --> 
													// veglist = brocoli,beans, + pumpkin , --> veglist =brocoli,beans,pumpkin
		}
		return veglist;
		
	}
	
	public ExtentReports extentreportObj()
	{
		ExtentSparkReporter reporter = new ExtentSparkReporter("./Report/pomreport.html");
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		return extent;
	}

	public File screenshot(WebDriver w, String testname) throws Exception
	{
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
	    String timestamp = LocalDateTime.now().format(dtf);
		TakesScreenshot ts = (TakesScreenshot)w;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshot/"+testname+"_"+timestamp+".png");
		Files.copy(src, dest);
		return dest;
		
	}
	
	
	@AfterMethod
	public void terminate()
	{
		w.quit();
	}
	
	
}
