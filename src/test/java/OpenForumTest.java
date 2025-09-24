import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenForumTest {
    private WebDriver driver;

    @Before
    public void initDriver(){
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
    }
    @Test
    public void returnToHomePageFromRegister(){
        driver.findElement(By.cssSelector("#footerPanel > ul:nth-child(1) > li:nth-child(6) > a")).click();
        driver.findElement(By.cssSelector("#builtin-discussions > div")).click();

        WebElement atmServices = driver.findElement(By.cssSelector("#page > div.page-minHeight > div.Frame > div > main > div.Frame-content > div > div > div > div:nth-child(1) > nav > span > span > a > span"));
        Assert.assertTrue(atmServices.isDisplayed());
    }

    @After
    public void quit(){
        driver.close();
    }
}
