package generic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import page_layers.DashboardPage;
import page_layers.LoginPage;

public class BasePage 
{
	WebDriver driver;
	LoginPage lp;
	DashboardPage dp;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		lp = new LoginPage();
		dp = new DashboardPage();
		lp.enterusn();
		lp.enterpsw();
		lp.clickloginbtn();
	}
	
	
	
	                                   
	@AfterMethod
	public void tearDown()
	{
		dp.clickprofile();
		dp.clicklogout();
		driver.quit();
	}
	
}
