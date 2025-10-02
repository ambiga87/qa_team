package pages;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class ProductPage {
	
	 private WebDriver dirver;	 
	 By prd1 = By.id("add-to-cart-sauce-labs-backpack");
	 By prd2 = By.xpath("//*[@id='add-to-cart-sauce-labs-backpack']");
//	 @FindBy(xpath = "//span[text()='Products']")
//     private static By prdTitle;
	 By cart = By.className("shopping_cart_badge");
	// private static By cartbadge;

	public ProductPage (WebDriver driver) {
		this.dirver = driver;		
	}
//	public void verifyProductpage() {
//		dirver.findElement(prdTitle).isDisplayed();			
//		
//		}
//	
	public void addProducttocart() {
		dirver.findElement(prd1).click();
		
		dirver.findElement(prd2).click();
		
		
	}
	
	public void verifycartcount(String count) {
		String actual = dirver.findElement(cart).getText();
		if(!actual.equals(count)) {
			throw new RuntimeException("Cart Count Mismatch");
		}
	}
}
