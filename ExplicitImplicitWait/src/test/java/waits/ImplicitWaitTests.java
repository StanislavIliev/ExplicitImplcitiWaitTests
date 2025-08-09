package waits;

import java.time.Duration;
import org.openqa.selenium.Point;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class ImplicitWaitTests {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // Implicit wait only here
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}

	@Test
	public void loginElementsPresenceTest() {
		WebElement username = driver.findElement(By.id("user-name"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement loginButton = driver.findElement(By.id("login-button"));

		Assert.assertTrue(username.isDisplayed());
		Assert.assertTrue(password.isDisplayed());
		Assert.assertTrue(loginButton.isDisplayed());
	}

	@Test
	public void invalidLoginErrorTest() {
		WebElement username = driver.findElement(By.id("user-name"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement loginButton = driver.findElement(By.id("login-button"));

		username.sendKeys("invalid_user");
		password.sendKeys("wrong_password");
		loginButton.click();

		WebElement errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']"));
		Assert.assertTrue(errorMessage.isDisplayed());
		Assert.assertTrue(errorMessage.getText().contains("Username and password do not match"));
	}

	@Test
	public void allLoginFormElementsPresentTest() {
		Assert.assertTrue(driver.findElement(By.id("user-name")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.className("login_logo")).isDisplayed());
	}

	@Test
	public void placeholderTextTest() {
		WebElement username = driver.findElement(By.id("user-name"));
		WebElement password = driver.findElement(By.id("password"));

		Assert.assertEquals(username.getAttribute("placeholder"), "Username");
		Assert.assertEquals(password.getAttribute("placeholder"), "Password");
	}

	@Test
	public void footerTextTest() {
		WebElement footer = driver.findElement(By.className("login_wrapper"));
		Assert.assertTrue(footer.getText().contains("Accepted usernames are:"));
	}

	@Test
	public void loginButtonPositionTest() {
		WebElement password = driver.findElement(By.id("password"));
		WebElement loginButton = driver.findElement(By.id("login-button"));

		Point passwordLocation = password.getLocation();
		Point buttonLocation = loginButton.getLocation();

		Assert.assertTrue(buttonLocation.getY() > passwordLocation.getY(),
				"Login button should be below password field");
	}

	@Test
	public void logoTest() {
		WebElement logo = driver.findElement(By.className("login_logo"));
		Assert.assertTrue(logo.isDisplayed());
		Assert.assertEquals(logo.getText(), "Swag Labs");
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
