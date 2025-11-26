package TestPackage;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class loginTest extends Baseclass
{	
	@Test(dataProvider = "excel" )
	public void login(String user ,String pass)
	{
		openURL("https://www.saucedemo.com/");
		l.doLogin(user,pass);
	}
		
	@DataProvider(name = "excel")   // it returns object [][]
	public Object[][] datareadExcel() throws Exception
	{
		FileInputStream fis = new FileInputStream("./Data/login.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh = wb.getSheetAt(0);
		int rowcount = sh.getLastRowNum();
		
		XSSFRow row = sh.getRow(0);
		int colcount = row.getLastCellNum();  //2
		
		Object obj [][] = new Object [rowcount][colcount];
		
		for(int i =0;i<rowcount;i++) //row 
		{
			row = sh.getRow(i+1);    //  i=1+ 1 =2
			
			for(int j= 0;j<colcount ;j++) //col
			{
				obj[i][j]= row.getCell(j).getStringCellValue();  //obj[0][0] ==su
																//obj[o][1] = sc
				 												//obj[1][0]=lu
																//obj[1][1] =sc
			}
		}
			
		return obj;  // user ,pas          obj[user][pass]
		
	}
	
	
}
