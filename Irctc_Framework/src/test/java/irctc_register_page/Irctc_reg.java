package irctc_register_page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_utilities.excel_utility;
import generic_utilities.java_utility;
import generic_utilities.property_utility;
import pom_page.irctcPomPage;

public class Irctc_reg {
	public static void main(String[] args) throws Throwable {
		WebDriver driver;
		
		//Creating the objects for utility
		
		property_utility plib = new property_utility();
		excel_utility elib = new excel_utility();
		java_utility jlib =  new java_utility();
		
		//Reading common data
		String Browser = plib.readfromproperty("browser");
		String URL = plib.readfromproperty("url");
	
		//Read from java file
		int randomNumber = jlib.getRandomNumber();
		long tenDigitRandomNumber = jlib.getTenDigitRandomNumber();
		
		//Read from Excel file
		String un = elib.readFromExcelFile("Sheet1", 1, 0);
		String fn = elib.readFromExcelFile("Sheet1", 1, 1);
		String pwd = elib.readFromExcelFile("Sheet1", 1, 2);
		String cnfpwd = elib.readFromExcelFile("Sheet1", 1, 3);
		String temp = elib.readFromExcelFile("Sheet1", 1, 4);
		String email = temp+randomNumber+"@gmail.com";
		long mNo = tenDigitRandomNumber;
		
		
		//Launch the browser
		if (Browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		else if (Browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
	
	irctcPomPage reg = new irctcPomPage(driver);
	reg.RegisterMethod(un, fn, pwd, cnfpwd, email, mNo);

//	irctcPomPage reg = new irctcPomPage(driver);
	//reg.RegisterMethod(un, fn, pwd, cnfpwd, email, mNo);
}

}