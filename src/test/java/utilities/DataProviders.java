package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

	//DataProvider 1
	
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
//		String path=".\\testData\\Opencart.oginData.xlsx";//taking xl file from testData
		// System.getProperty("user.dir") points to your project's root folder
		String path = System.getProperty("user.dir") + "\\testData\\Opencart.LoginData.xlsx";

		
		ExcelUtility xlutil=new ExcelUtility(path);//creating an object for XLUtility
		
		int totalrows = xlutil.getRowCount("Sheet1");    
		int totalcols = xlutil.getCellCount("Sheet1", 1);
		        
		String logindata[][] = new String[totalrows][totalcols]; // Size should match data rows

		for(int i=1; i<=totalrows; i++) // i=1 is the first data row in Excel
		{        
		    for(int j=0; j<totalcols; j++) 
		    {
		        logindata[i-1][j] = xlutil.getCellData("Sheet1", i, j);
		    }
		}
		System.out.println("Total Rows Found: " + totalrows);
	    System.out.println("Total Columns Found: " + totalcols);
	return logindata;//returning two dimension array
				
	}
	//DataProvider 2
	//DataProvider 3
	//DataProvider 4
}

