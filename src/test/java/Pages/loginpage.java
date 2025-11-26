package Pages;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import TestPackage.Baseclass;

public class loginpage 
{
	WebDriver w ; 
	@FindBy(css = "#user-name")WebElement user;
	@FindBy(css = "#password")WebElement pass;
	@FindBy(css = "#login-button")WebElement loginbtn;
	
	public loginpage(WebDriver w) 
	{
		this.w=w;
		PageFactory.initElements(w, this);
		
	}
	
	public void doLogin(String username, String password)
	{
		user.sendKeys(username);
		pass.sendKeys(password);
		loginbtn.click();
		String actual = w.getCurrentUrl();
		String expected = "https://www.saucedemo.com/inventory.html";
		
		assertEquals(actual, expected);
		
		
	}
	

}
