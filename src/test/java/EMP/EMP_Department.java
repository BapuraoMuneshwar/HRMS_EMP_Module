package EMP;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EMP_Department {
	WebDriver driver;
	
	public EMP_Department(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Department']")
	WebElement txt_department;
	
	@FindBy(xpath="//button[@class='action-button']")
	WebElement txt_back_button;
	
	
	public void select_department() throws InterruptedException
	{
		
		txt_department.click();
		Thread.sleep(2000);
	}
	
	public void select_back_Button() throws InterruptedException
	{
		
		txt_back_button.click();
		Thread.sleep(1000);
	}

}
