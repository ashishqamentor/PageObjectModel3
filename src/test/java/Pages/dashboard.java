package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class dashboard
{

	WebDriver w;
	
	@FindBy(xpath ="//input[@type='search']" )WebElement search;
	@FindBy(xpath = "//button[contains(text(),'ADD TO CART')]")WebElement addBtn;

	
	public dashboard(WebDriver a ) {
		// TODO Auto-generated constructor stub
		this.w =a;
		PageFactory.initElements(w, this);
	}


	public void addtokart(String veg) throws InterruptedException
	{		
		search.sendKeys(veg);
		Thread.sleep(2000);
		addBtn.click();
		search.clear();
	}
	

	public void filter()
	{
		
		
	}
	

	
	
}
