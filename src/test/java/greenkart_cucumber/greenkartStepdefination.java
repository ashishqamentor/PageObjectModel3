package greenkart_cucumber;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.google.common.io.Files;

import TestPackage.Baseclass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class greenkartStepdefination extends Baseclass
{

   @Given("user is on greenkart site")
   public void user_is_on_greenkart_site() throws Exception
   {
	   initalize();
	   openURL("https://rahulshettyacademy.com/seleniumPractise/#/");
   }
	
	@When("user adds vegitable in basket")
	public void user_adds_vegitable_in_basket() throws Exception
	{
		String veglist=	exceldatRead("./Data/login.xlsx",1);  /// vellist = brocoli ,beans,pumpkin, capsicum
	    String src[]=veglist.split(",");
	    for(String temp :src)
	    {
	    	System.out.println(temp);
	    	d.addtokart(temp);
	  
	    }
	}
   
	@Then("user performs checkout journey")
	public void user_performs_checkout_journey()
	{
		  c.checkoutjourny("ashish", "India");
	}
	
	@And("confirm message is displyed")
	public void confirm_message_is_displyed() throws Exception
	{
		TakesScreenshot tc = (TakesScreenshot)w;
		File src = tc.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshot/greenkartcucumber.png");
		Files.copy(src,dest);
		terminate();
	}
	
}
