package Stepdef;

import org.junit.Assert;
import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.HomePageHRM;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepdef {
	@Given("utilisateur est sur la page d acceuill")
	public void utilisateur_est_sur_la_page_d_acceuill() {
	    Config.driver=new ChromeDriver();
	    Config.maximizeWindow();
	    String url="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	    Config.driver.get(url);
	}
	
	@When("utilisateur clique sur chaque {string}")
	public void utilisateur_clique_sur_chaque(String menu) {
	 HomePageHRM page= new HomePageHRM();
	 page.ClickOnMenu(menu);
	    		
	}
	@Then("la page menu est affichée {string}")
	public void la_page_menu_est_affichée(String menu) {
	    HomePageHRM page=new HomePageHRM();
	    
	    String Actuelmessage= page.verifmsgmenu();
	    Assert.assertEquals(menu, Actuelmessage);
	    Config.driver.quit();
	}

}
