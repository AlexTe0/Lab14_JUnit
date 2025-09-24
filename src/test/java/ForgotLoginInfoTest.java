import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ForgotLoginInfoTest {
    private WebDriver driver;

    @Before
    public void initDriver(){
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
    }
    @Test
    public void forgotLoginInfo() {
        driver.findElement(By.cssSelector("#loginPanel > p:nth-child(2) > a")).click();
        driver.findElement(By.id("firstName")).sendKeys("Ciuflea");
        driver.findElement(By.id("lastName")).sendKeys("Spataru");
        driver.findElement(By.id("address.street")).sendKeys("Str.Smecheriei nr.2");
        driver.findElement(By.id("address.city")).sendKeys("Dolaresti");
        driver.findElement(By.id("address.state")).sendKeys("Smecheresti");
        driver.findElement(By.id("address.zipCode")).sendKeys("222333");
        driver.findElement(By.id("ssn")).sendKeys("123456789");
        driver.findElement(By.cssSelector("#lookupForm > table > tbody > tr:nth-child(8) > td:nth-child(2) > input"));

        WebElement welcomeTextElement = driver.findElement(By.cssSelector("#rightPanel > h1"));
        String expectedText = "Successfully retrieved login info!";
        String actualText = welcomeTextElement.getText();

        Assert.assertEquals(expectedText, actualText);


    }

    @After
    public void quit(){
        driver.close();
    }
}
