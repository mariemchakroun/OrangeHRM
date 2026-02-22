package Stepdef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginHRMStepdef {

	
	@Given("Admin is on LoginPage")
	public void admin_is_on_login_page() {
	    Config.driver= new ChromeDriver();
	    Config.maximizeWindow();
	    String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	    Config.driver.get(url);
	}
	@When("Admin enter correct username {string} and correct password {string}")
	public void admin_enter_correct_username_and_correct_password(String nom, String pwd) {
	    LoginPage x =new LoginPage();
	    x.Connect(nom, pwd);
		
	}
	@Then("Admin is directed to home page that containes MSG {string}")
	public void admin_is_directed_to_home_page_that_containes_msg(String verif) {
	    LoginPage x=new LoginPage();
	    x.verifMSGLogin(verif);
	}

@When("Admin enter incorrect username {string} and incorrect password {string}")
public void admin_enter_incorrect_username_and_incorrect_password(String nom, String pwd) {
   LoginPage pg=new LoginPage();
   pg.Connect(nom,pwd) ;
}
@Then("Admin is still on login page that contains message {string}")
public void admin_is_still_on_login_page_that_contains_message(String verifMsg) {
    LoginPage pg= new LoginPage();
    pg.verifInvalidlogin(verifMsg);
}
}

