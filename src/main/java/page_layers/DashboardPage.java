package page_layers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DashboardPage 
{
	private By dashboard= By.xpath("//h6[.='Dashboard']");
	private By profile= By.xpath("//span[@class='oxd-userdropdown-tab']");
	private By logout= By.xpath("//a[.='Logout']");
	private WebDriver driver;
	
	public void DashboardPage(WebDriver driver)
	{
		this.driver=driver;
	}
	public WebElement getDashboard()
	{
		WebElement dashboardelement = driver.findElement(dashboard);
		return dashboardelement;
	}
	public void clickprofile()
	{
		driver.findElement(profile).click();
	}
	public void clicklogout()
	{
		driver.findElement(logout).click();
	}
}
