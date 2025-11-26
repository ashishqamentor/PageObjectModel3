package TestPackage;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class greenkartTest extends Baseclass
{

	@Parameters({"url", "promo" ,"country","path","index"})
	@Test // verify end to end 
	public void verify_end_to_end (String a,String b,String c1,String p, int i) throws Exception //verify cheokout journy
	{
		openURL(a);
	    String veglist=	exceldatRead(p, i);  /// vellist = brocoli ,beans,pumpkin, capsicum
		
	    String src[]=veglist.split(",");
	    
	    for(String temp :src)
	    {
	    	System.out.println(temp);
	    	d.addtokart(temp);	
	    }

	    c.checkoutjourny(b,c1);
	}
	
	
	
	
	
	
	
}
