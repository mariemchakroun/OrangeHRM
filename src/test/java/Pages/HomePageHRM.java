package Pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePageHRM {

	@FindBy(xpath="/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li/a/span")
	List<WebElement> menus;
	@FindBy(xpath="/html/body/div/div[1]/div[1]/header/div[1]/div[1]/span/h6")
	WebElement verifmenu;
	
	public HomePageHRM() {
		PageFactory.initElements(Config.driver,this);
	}
	public void ClickOnMenu(String menuName) {
		try {
		for(WebElement menu:menus) {
			if(menu.getText().contains(menuName)) {
				menu.click();
			}
		}
		}catch (Exception e) {
			// TODO: handle exception
		}
	}
		public String verifmsgmenu() {
			String actueltext=verifmenu.getText();
			return actueltext;
		}
}
