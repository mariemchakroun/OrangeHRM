package Stepdef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.LoginPage;
import io.cucumber.java.en.Given;

public class CommunStepDef {
	@Given("utilisateur est connecté avec le bon username {string} et le bon password {string}")
	public void utilisateur_est_connecté_avec_le_bon_username_et_le_bon_password(String nom, String pwd) {
	    Config.driver=new ChromeDriver();
	    Config.maximizeWindow();
	    String url="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	    Config.driver.get(url);
	    LoginPage p=new LoginPage();
	    p.Connect(nom, pwd);
	}
}