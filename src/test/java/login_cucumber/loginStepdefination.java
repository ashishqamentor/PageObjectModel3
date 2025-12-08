package login_cucumber;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.asserts.SoftAssert;

import TestPackage.Baseclass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginStepdefination extends Baseclass
{

	@Given("user is on login page")
	public void user_is_on_login_page() throws Exception
	{
		initalize();
		openURL("https://www.saucedemo.com/");
	}
	
	@When("^user enters (.+) and (.+)$")
	public void user_enters_username_and_password(String user, String pass)
	{
		w.findElement(By.cssSelector("#user-name")).sendKeys(user);
		w.findElement(By.cssSelector("#password")).sendKeys(pass);
	}
	
	@And("click on login button")
	public void click_on_login_button()
	{
		w.findElement(By.cssSelector("#login-button")).click();
	}
	
	@Then("Iventory page {string} should display.")
	public void inventorypage(String expectedUrl)
	{
		System.out.println(expectedUrl);
		String currenturl = w.getCurrentUrl();

		SoftAssert a = new SoftAssert();
		a.assertEquals(currenturl, expectedUrl);
		w.quit();	
		
		a.assertAll();
		
	}
	
}
