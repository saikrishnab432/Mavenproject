package dataDriven;

import org.testng.annotations.Test;

import jxl.Sheet;
import jxl.Workbook;

import jxl.JXLException;

import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class datadriven_using_excel {

	WebDriver driver;

	@Test
	public void loginusingexcel() throws InterruptedException, IOException, JXLException {
		driver.get("https://www.techlearn.in/admin");
		Thread.sleep(2000);
		
		FileInputStream fi = new FileInputStream("D:\\Lib\\TestData\\Book1login.xlsx");
		Workbook w =  Workbook.getWorkbook(fi);
		Sheet s = w.getSheet("Sheet1");
		
		driver.findElement(By.xpath("//input[@id=\"user_login\"]")).sendKeys(s.getCell(0,1).getContents());
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id=\"user_pass\"]")).sendKeys(s.getCell(1,1).getContents());
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id=\"wp-submit\"]")).click();


	}
	@BeforeTest
	public void beforeTest() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();		

	}

}
