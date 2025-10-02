package stepDefinitions;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.ProductPage;
import utils.DriverFactory;

public class LoginSteps {
    WebDriver driver;
    LoginPage loginpage;
    ProductPage productpage;
    
//    @BeforeAll
//    public static void beforeAll() {
//    	DriverFactory.getDriver();
//    }
//    
//    @AfterAll
//    public static void afterAll() {
//    	DriverFactory.quitDriver();
//    }

    @Given("user is on login page")
    public void user_is_on_login_page() {
    	
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
    	
    	loginpage = new LoginPage(driver);
    	loginpage.enterUsername(username);
    	loginpage.enterPassword(password);
    	
//        driver.findElement(By.id("user-name")).sendKeys(username);
//        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("clicks login button")
    public void clicks_login_button() {
    	loginpage.clickLogin();
      //  driver.findElement(By.id("login-button")).click();
    }

    @Then("user should see products page")
    public void user_should_see_products_page() {
        loginpage.isProductsPageDisplayed();
        
//        try {
//            // Wait for alert to appear
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
//
//            // Print alert text (optional)
//            System.out.println("Alert text: " + alert.getText());
//
//            // Accept the alert (OK button)
//            alert.accept();
//
//            // OR dismiss the alert (Cancel button)
//            // alert.dismiss();
//
//        } catch (NoAlertPresentException e) {
//            System.out.println("No alert found.");
//        }
        
       // Alert alert = driver.switchTo().alert();
       // alert.accept();
        //driver.quit();
    }
    
    // Products Page
    
//    @When("User adds Products to the cart")
//    public void user_adds_products_to_the_cart() {
//    	
//    	productpage = new ProductPage(driver);
//    	productpage.addProducttocart();
//        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
//    }
//    
//    
//    @Then("The cart badge should show {string}")
//      public void the_cart_badge_should_show(String string) {
//      productpage.verifycartcount(string);
//     }
    
    @When("User adds {string} to the cart")
    public void user_adds_to_the_cart(String string) {
    	productpage = new ProductPage(driver);
    	productpage.addProducttocart();
    }
    
//    @When("User adds {string} to the cart")
//    public void user_adds_to_the_cart(String string) {
//    	productpage = new ProductPage(driver);
//    	productpage.addProducttocart();
//        
//    }

    @Then("The cart badge should show {string}")
    public void the_cart_badge_should_show(String string) {
        productpage.verifycartcount(string);
    }
    
 // Product Page
	
 	// = new ProductPage(driver);
// 	ProductPage productpage = new ProductPage(driver);
// 	
// 	
// 	@Given("User is logged in to SauceDemo")
// 	public void user_is_logged_in_to_sauce_demo() {
// 		
// 	  productpage.verifyProductpage();
// 	}
//
// 	@When("User adds a products to the cart")
// 	public void user_adds_a_products_to_the_cart(String productname) {
// 		
// 		    productpage.addProducttocart(productname);
// 	}
//
// 	@And("")
// 	
// 	@Then("The cart badge should show {string}")
// 	public void the_cart_badge_should_show(String count) {
// 		
// 		productpage.verifycartcount(count);	    
// 	}
// 	
// 	// User logout 
//
// 	@Given("User is logged on the Saucedemo")
// 	public void user_is_logged_on_the_saucedemo() {
// 	    
// 		//driver.get("https://www.saucedemo.com/inventory.html");
// 	}
//
// 	@When("User clicks on the Menu")
// 	public void user_clicks_on_the_menu() {
// 		
// 		
// 		driver.findElement(By.id("react-burger-menu-btn")).click();        
//         wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("bm-menu-wrap")));
// 	}
//
// 	@And("User clickon the logout")
// 	public void user_clickon_the_logout() {
// 	    
// 		WebElement logoutbtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link")));
//         logoutbtn.click();        
//         wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
//          System.out.println(" Logged out successfully!");
//        
// 	}
//
// 	@Then("User should be redirected to the login page")
// 	public void user_should_be_redirected_to_the_login_page() {
// 	    
// 		boolean visible = driver.findElement(By.id("login-button")).isDisplayed();
//         if (!visible) {
//             throw new AssertionError("Login page is not displayed");
//         } 
// 	}

}