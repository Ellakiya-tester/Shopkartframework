package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	
	By username= By.name("username");
	
	By password =By.name("password");
	

	By button =By.xpath("//button[@id='login-submit']");
	
	public LoginPage(WebDriver driver) {
		this.driver= driver;
	}
	
	
	public void enterusername(String user) {
		driver.findElement(username).sendKeys(user);
	}
	
	
	public void enterpassword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	
	
	public void clicksubmit() {
		driver.findElement(button).click();
	}
	
	
	public void login(String user, String pass) {
		enterusername(user);
		enterpassword(pass);
		clicksubmit();
		
	}

}
