package utilities;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

public class DataProviders {

//DataProvider 1

    @DataProvider(name="LoginData")
    public String [][] getData() throws IOException
    {
        String path=".\\testData\\Opencart_LoginData.xlsx"; //taking xl file from testData

        ExcelUtility xlutil=new ExcelUtility(path); //creating an object for XLUtility

        int totalrows=xlutil.getRowCount("Sheet1");
        int totalcols=xlutil.getCellCount("Sheet1",1);

        String logindata[][]=new String[totalrows][totalcols]; //created for two dimension array which can store data

        for(int i=1;i<=totalrows;i++)  //1  //read the data from xl storing in two demensional array
        {
            for(int j=0;j<totalcols;j++)  //0     i is rows j is col
            {
                logindata[i-1][j]= xlutil.getCellData("Sheet1", i, j);  //1,0	
            }
        }
        return logindata; //returning two dimension array
    }
    @DataProvider(name = "ChatBotQuestions")
    public Object[][] chatBotDataProvider(ITestContext context) throws IOException {
        // Get Excel file path from TestNG parameter
        String excelPath = context.getCurrentXmlTest().getParameter("excelFile");

        if (excelPath == null || excelPath.isEmpty()) {
            excelPath = ".\\TestData\\ChatBot.xlsx"; // Default path
        }

        ExcelUtility xlutil = new ExcelUtility(excelPath);
        int totalRows = xlutil.getRowCount("Sheet1");

        List<Object[]> data = new ArrayList<>();
        int index = 1;

        for (int i = 1; i <= totalRows; i++) {
            String flag = xlutil.getCellData("Sheet1", i, 0);
            if ("Yes".equalsIgnoreCase(flag.trim())) {
                String question = xlutil.getCellData("Sheet1", i, 1);
                String expectedStatus = xlutil.getCellData("Sheet1", i, 2);
                String expectedSQLText = xlutil.getCellData("Sheet1", i, 3);
                String questionTheme = xlutil.getCellData("Sheet1", i, 4);
                String schema = xlutil.getCellData("Sheet1", i, 5);
                data.add(new Object[]{question, index++, expectedStatus, expectedSQLText,questionTheme,schema});
            }
        }

        return data.toArray(new Object[0][0]);
    }
	
}