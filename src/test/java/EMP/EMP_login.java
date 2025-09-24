package EMP;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EMP_login {
	
	WebDriver driver;
	
	public EMP_login(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@class=\"switch-btn\"]")
	WebElement txt_switch_To_user;
	
	@FindBy(xpath="//input[@placeholder=\"Enter your username\"]")
	WebElement txt_username;
	
	@FindBy(xpath="//input[@type=\"password\"]")
	WebElement txt_password;
	
	@FindBy(xpath="//button[@class=\"login-btn\"]")
	WebElement txt_Login;
	
	
	public void switch_To_User()
	{
		txt_switch_To_user.click();
	}
	
	public void username(String name)
	{
		txt_username.sendKeys(name);
	}
	
	public void password(String pwd)
	{
		txt_password.sendKeys(pwd);
	}
	
	public void login() throws InterruptedException
	{
		txt_Login.click();
		Thread.sleep(2000);
	}
	

}
