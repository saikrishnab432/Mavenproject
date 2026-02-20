package dataDriven;

import org.testng.annotations.Test;

import jxl.JXLException;
import jxl.Sheet;
import jxl.Workbook;

import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class DataDrivenProgram {
	WebDriver driver;

	@Test
	public void SeleniumlearnLogin() throws IOException, JXLException, Exception {
		Thread.sleep(3000);
		driver.get("https://www.seleniumlearn.com/admin");
		Thread.sleep(3000);
		
		FileInputStream fi = new FileInputStream("D:\\Lib\\TestData\\TestLogin.xls"); // Here your excelsheet path.
		Workbook w = Workbook.getWorkbook(fi);
		Sheet s = w.getSheet("Sheet1");  

		driver.findElement(By.xpath("//input[@id='user_login']")).sendKeys(s.getCell(0,1).getContents());
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='user_pass']")).sendKeys(s.getCell(1, 1).getContents());
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='wp-submit']")).click(); 
	} 
	
	

	@BeforeTest
	public void beforeTest() {
	  	driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

}