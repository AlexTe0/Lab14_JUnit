import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddToCartAndRemoveTest {
    private WebDriver driver;

    @Before
    public void initDriver(){
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void addToCartAndRemoveTest() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        driver.findElement(By.cssSelector("#item_4_title_link > div")).click();
        driver.findElement(By.id("add-to-cart")).click();
        driver.findElement(By.id("remove")).click();
        driver.findElement(By.id("add-to-cart")).click();
        driver.findElement(By.cssSelector("#shopping_cart_container > a")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("Ciuflea");
        driver.findElement(By.id("last-name")).sendKeys("Spataru");
        driver.findElement(By.id("postal-code")).sendKeys("123456");
        driver.findElement(By.id("continue")).click();
        driver.findElement(By.id("finish")).click();

        WebElement welcomeTextElement = driver.findElement(By.cssSelector("#checkout_complete_container > h2"));
        String expectedText = "Thank you for your order!";
        String actualText = welcomeTextElement.getText();

        Assert.assertEquals(expectedText, actualText);

        Thread.sleep(8000);


    }
    @After
    public void quit(){
        driver.close();
    }
}
