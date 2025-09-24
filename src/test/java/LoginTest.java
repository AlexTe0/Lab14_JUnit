import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    private WebDriver driver;

    @Before
    public void initDriver(){
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/register.htm");
    }
//    @Test
//    public void initDriver2(){
//        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com/");
//    }

    @Test
    public void loginWithValidData() throws InterruptedException {

        driver.findElement(By.cssSelector("#loginPanel > form > div:nth-child(2) > input")).sendKeys("Ciuflea_Regele");
        driver.findElement(By.cssSelector("#loginPanel > form > div:nth-child(4) > input")).sendKeys("regeleBanilor3");
        driver.findElement(By.cssSelector("#loginPanel > form > div:nth-child(5) > input")).click();

        WebElement welcomeTextElement = driver.findElement(By.cssSelector("#rightPanel > h1"));
        String expectedText = "Welcome!";
        String actualText = welcomeTextElement.getText();

        Assert.assertEquals(expectedText, actualText);

        Thread.sleep(3000);
    }

//    @Test
//    public void loginWithValidData2() throws InterruptedException {
//
//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        driver.findElement(By.id("login-button")).click();
//
//        Thread.sleep(3000);
//
//    }
    @After
    public void quit(){
        driver.close();
    }
}
