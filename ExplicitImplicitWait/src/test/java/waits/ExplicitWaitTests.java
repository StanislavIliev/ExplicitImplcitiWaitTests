package waits;

import java.util.HashMap;
import java.util.List;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.Map;

public class ExplicitWaitTests {

    WebDriver driver;
    WebDriverWait wait;


    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void failedLoginShowsErrorTest() {
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebElement error = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='error']"))
        );
        Assert.assertTrue(error.getText().toLowerCase().contains("locked out"), "Expected lockout error message");
    }

    @Test
    public void cartBadgeAppearsAfterAddTest() {
        login();
        handleChangePasswordPopup();

        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack")));
        addToCartBtn.click();
        
        WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.className("shopping_cart_badge")));
        Assert.assertEquals(cartBadge.getText(), "1");
    }

    // Replacing spinner test with real inventory load test
    @Test
    public void inventoryLoadsSuccessfullyTest() {
        login();
        WebElement inventory = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("inventory_container")));
        Assert.assertTrue(inventory.isDisplayed());
    }

    @Test
    public void logoutRedirectsToLoginTest() {
        login();
        handleChangePasswordPopup();


        WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.id("react-burger-menu-btn")));
        menuButton.click();

        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(
            By.id("logout_sidebar_link")));
        logout.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
    }

    @Test
    public void inventoryItemCountTest() {
        login();

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.className("inventory_item"), 5)); // SauceDemo shows 6 items
        handleChangePasswordPopup();

        List<WebElement> items = driver.findElements(By.className("inventory_item"));
        Assert.assertEquals(items.size(), 6);
    }

    @Test
    public void successfulLoginTest() {
        login();

        WebElement inventoryContainer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container"))
        );
        handleChangePasswordPopup();

        Assert.assertTrue(inventoryContainer.isDisplayed());
    }

    @Test
    public void logoutTest() {
        login();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container")));
        handleChangePasswordPopup();

        WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn")));
        menuButton.click();

        WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link")));
        logoutLink.click();

        WebElement loginButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
        Assert.assertTrue(loginButton.isDisplayed());
    }

    @Test
    public void addToCartAndRemoveTest() {
        login();

        // Wait for inventory page to load
        wait.until(ExpectedConditions.urlContains("inventory"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container")));
        handleChangePasswordPopup();

        // Add item to cart
        WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack"))
        );
        addToCartBtn.click();

        // Click on cart icon
        WebElement cartIcon = wait.until(
                ExpectedConditions.elementToBeClickable(By.className("shopping_cart_link"))
        );
        cartIcon.click();

        // Verify item in cart
        WebElement itemName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name"))
        );
        Assert.assertEquals(itemName.getText(), "Sauce Labs Backpack");

        // Remove item from cart
        WebElement removeBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("remove-sauce-labs-backpack"))
        );
        removeBtn.click();

        // Click "Continue Shopping" to go back to inventory
        WebElement continueShopping = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("continue-shopping"))
        );
        continueShopping.click();

        // Verify "Add to cart" button is back on inventory page
        WebElement addToCartAgain = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("add-to-cart-sauce-labs-backpack"))
        );
        Assert.assertTrue(addToCartAgain.isDisplayed());

        // Check cart badge is gone
        boolean isCartBadgePresent = driver.findElements(By.className("shopping_cart_badge")).size() > 0;
        Assert.assertFalse(isCartBadgePresent);
    }

    private void fillInputs() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    private void login() {
        fillInputs();
        driver.findElement(By.id("login-button")).click();
        
    }

    private void handleChangePasswordPopup() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement popup = shortWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("change-password-popup-id"))); // Replace with actual locator
            WebElement closeButton = popup.findElement(By.className("close-btn-class")); // Replace with actual locator
            closeButton.click();

            // Optionally wait for popup to disappear
            wait.until(ExpectedConditions.invisibilityOf(popup));
        } catch (TimeoutException e) {
            // Popup didn't appear, safe to continue
        }
    }

    
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
