package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class checkout 
{

	WebDriver w; ///null
	
	@FindBy(xpath = "//a[@class='cart-icon'] ")WebElement carticon;
	@FindBy(xpath = "//button[contains(text(),'PROCEED TO CHECKOUT')]")WebElement proceed;
	@FindBy(xpath = "//input[@placeholder='Enter promo code']")WebElement promocode;
	@FindBy(xpath = "//button[contains( text(), 'Apply' )]")WebElement applyBtn;
	@FindBy(xpath = "//button[contains( text(), 'Place Order' )]")WebElement placeorderBtn;
	@FindBy(xpath = "//select")WebElement country;
	@FindBy(css = ".chkAgree")WebElement chkbx;
	@FindBy(xpath = "//button[contains( text(), 'Proceed' )]")WebElement Proceedfinal;
	
	public checkout(WebDriver w2)
	{
		this.w =w2;
		PageFactory.initElements(w, this);
		
	}

	public void checkoutjourny(String promo, String countryname)
	{
		carticon.click();
		proceed.click();
		promocode.sendKeys(promo);
		applyBtn.click();
		placeorderBtn.click();
		
		Select s = new Select(country);
		s.selectByVisibleText(countryname);
		
		chkbx.click();
		Proceedfinal.click();
	}

	
	
	
	
	
}
