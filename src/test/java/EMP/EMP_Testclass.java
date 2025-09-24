package EMP;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import utility.DataDriven_Class;

public class EMP_Testclass {
	WebDriver driver;
	
	@BeforeClass
	public void brouser_SetUP()
	{
	    driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://54.172.43.105:4200/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test
	public void LoginTest() throws IOException, InterruptedException
	{
		EMP_login baseclass= new EMP_login(driver);
		DataDriven_Class datadriven= new DataDriven_Class();
		
		baseclass.switch_To_User();
		baseclass.username(datadriven.readData(1, 0));
		baseclass.password(datadriven.readData(1, 1));
		baseclass.login();
	}
	
	
	@Test
	public void departmentTest() throws InterruptedException
	{
		EMP_Department dept = new EMP_Department(driver);
		
		dept.select_department();
		
		dept.select_back_Button();
	}
	
	@Test
	public void payrollTest() throws InterruptedException
	{
		EMP_Payroll payroll=new EMP_Payroll(driver);
		
		payroll.select_payroll();
		payroll.select_month();
		payroll.select_year();
		payroll.view_Payroll();
		payroll.download_Payslip();
	}
	

//	@AfterClass
//	void teardown() {
		
//			driver.quit(); 
//		}

}
