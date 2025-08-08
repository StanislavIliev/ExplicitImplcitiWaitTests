package waits;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ExplicitImplicitWaitTesting {


    WebDriver driver;

    @BeforeMethod
    public void setUpMethod() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }
    @Test
    public void test1() {
   	 WebElement button = driver.findElement(By.id("login-button"));
   	 	Assert.assertEquals(button.isDisplayed(), true);
   	 	Assert.assertEquals(button.isEnabled(), true);
    }
    
    @Test
    public void test2() {
      	 WebElement username = driver.findElement(By.id("user-name"));
      	 	Assert.assertEquals(username.isDisplayed(), true);
      	 	Assert.assertEquals(username.isEnabled(), true);
    }

    @Test
    public void test3() {
      	 WebElement username = driver.findElement(By.id("password"));
      	 	Assert.assertEquals(username.isDisplayed(), true);
      	 	Assert.assertEquals(username.isEnabled(), true);
    }

    @Test
    public void test4() {
      	 WebElement logo = driver.findElement(By.className("login_logo"));
      	 Assert.assertEquals(logo.isDisplayed(), true);
      	Assert.assertEquals(logo.getText(), "Swag Labs");
    }
     @Test
     public void test5() {
    	 fillInputs();
    	 WebElement button = driver.findElement(By.id("login-button"));
    	 button.click();
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	    WebElement inventoryContainer = wait.until(
    	        ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container"))
    	    );

    	    // Assert inventory container is displayed (means login successful)
    	    Assert.assertTrue(inventoryContainer.isDisplayed());

    	    // Optional: Assert URL contains "inventory.html"
    	    Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    	    }
     
     @Test
     public void test6() {
         // Step 1: Login
         fillInputs();
         WebElement loginButton = driver.findElement(By.id("login-button"));
         loginButton.click();

         // Step 2: Wait until inventory page is loaded
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement inventoryContainer = wait.until(
             ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container"))
         );
         Assert.assertTrue(inventoryContainer.isDisplayed());

         // Step 3: Click burger menu button
         WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn")));
         menuButton.click();

         // Step 4: Click logout link after it becomes clickable
         WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link")));
         logoutLink.click();

         // Step 5: Verify we're back on the login page
         WebElement loginButtonAgain = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
         Assert.assertTrue(loginButtonAgain.isDisplayed());
         Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
     }
     
     @Test
     public void test7() {
         // Step 1: Login using fillInputs
         fillInputs();
         WebElement loginButton = driver.findElement(By.id("login-button"));
         loginButton.click();

         // Step 2: Wait for inventory page to load
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement inventoryContainer = wait.until(
             ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container"))
         );
         Assert.assertTrue(inventoryContainer.isDisplayed());

         // Step 3: Click "Add to cart" for Sauce Labs Backpack
         WebElement addToCartButton = wait.until(
             ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack"))
         );
         addToCartButton.click();

         // Step 4: Click on the cart icon
         WebElement cartIcon = wait.until(
             ExpectedConditions.elementToBeClickable(By.className("shopping_cart_link"))
         );
         cartIcon.click();

         // Step 5: Verify that Sauce Labs Backpack is in the cart
         WebElement cartItemName = wait.until(
             ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name"))
         );
         Assert.assertEquals(cartItemName.getText(), "Sauce Labs Backpack");
     }
     
     @Test
     public void test8() {
         // Step 1: Login
         fillInputs();
         WebElement loginButton = driver.findElement(By.id("login-button"));
         loginButton.click();

         // Step 2: Wait for inventory page
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container")));

         // Step 3: Add "Sauce Labs Backpack" to cart
         WebElement addToCartBtn = wait.until(
             ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack"))
         );
         addToCartBtn.click();

         // Step 4: Wait for the "Remove" button to be clickable (more reliable than just visible)
         WebElement removeBtn = wait.until(
             ExpectedConditions.elementToBeClickable(By.id("remove-sauce-labs-backpack"))
         );
         Assert.assertTrue(removeBtn.isDisplayed(), "Remove button should appear after adding item");

         // Step 5: Click the "Remove" button
         removeBtn.click();

         // Step 6: Confirm that "Add to cart" button is back again
         WebElement addToCartBtnAfterRemove = wait.until(
             ExpectedConditions.visibilityOfElementLocated(By.id("add-to-cart-sauce-labs-backpack"))
         );
         Assert.assertTrue(addToCartBtnAfterRemove.isDisplayed(), "Add to cart button should return after item is removed");

         // Step 7: Optional - Verify cart badge is no longer present
         boolean isCartBadgePresent = driver.findElements(By.className("shopping_cart_badge")).size() > 0;
         Assert.assertFalse(isCartBadgePresent, "Cart should be empty after item is removed");
     }


     @AfterMethod
     public void tearDown() {
         if (driver != null) {
             driver.quit();
         }
     }
    private void fillInputs() {
    	WebElement username= driver.findElement(By.id("user-name"));
    	username.sendKeys("standard_user");
    	WebElement password = driver.findElement(By.id("password"));
    	password.sendKeys("secret_sauce");
    }
    
    }
    
