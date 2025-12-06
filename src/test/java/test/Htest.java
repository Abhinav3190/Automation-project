package test;

import java.io.IOException;

import org.testng.annotations.Test;

import base.Hbase;
import page.Hpage;
import util.ExcelUtilities;


public class Htest extends Hbase{
	@Test
	public void setup() throws IOException {
		Hpage ob=new Hpage(driver);
		
		String xl = "D:\\SOFTWARE TESTING\\Book1.xlsx";
		String Sheet="Sheet1";
		int rowCount = ExcelUtilities.getRowCount(xl, Sheet);
		for(int i=1;i<=rowCount;i++)
		{
			String UserName = ExcelUtilities.getCellValue(xl, Sheet, i, 0);
			System.out.println("User name-----------"+UserName);
			String pwd=ExcelUtilities.getCellValue(xl, Sheet, i, 1);
			System.out.println("Password-----------"+pwd);
		
		
		
		ob.title();
		ob.logog();
		ob.login();
		ob.values(UserName, pwd);
		ob.hover();
		ob.pc();
		ob.addcart();
		ob.home();
		ob.buld();
		ob.slider();
		ob.saves();
		//ob.cart1();
		ob.cartdis();
		ob.screenshot();
	}
	

}}
