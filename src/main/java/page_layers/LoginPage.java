package page_layers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage 
{
	private By usn = By.name("username");
	private By psw = By.name("password");
	private By loginbtn = By.xpath("//button[.=' Login ']");
	private WebDriver driver;
	
	public void Loginpage(WebDriver driver)
	{
		this.driver= driver;
	}
	public void enterusn()
	{
		driver.findElement(usn).sendKeys("Admin");
	}
	public void enterpsw()
	{
		driver.findElement(psw).sendKeys("admin123");
	}
	public void clickloginbtn()
	{
		driver.findElement(loginbtn).click();
	}
	
}
