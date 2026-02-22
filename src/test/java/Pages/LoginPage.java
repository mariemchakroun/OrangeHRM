package Pages;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class LoginPage {

	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")
	WebElement username;
	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")
	WebElement password;
	@FindBy(tagName="h6")
	WebElement verif;
	@FindBy (xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p")
	WebElement verifinvalid;
	
	public LoginPage() {
		PageFactory.initElements(Config.driver, this);
	}
	public void Connect(String nom, String pwd) {
		Config.attente(10);
		username.sendKeys(nom);
		password.sendKeys(pwd+Keys.ENTER);
		
	}
	public void verifMSGLogin(String verifMsg) {
		String ActuelText=verif.getText();
		Assert.assertEquals(verifMsg, ActuelText);
	}
	public void verifInvalidlogin(String verifMsg) {
		String ActuelText=verifinvalid.getText();
		Assert.assertEquals(verifMsg, ActuelText);
}
}