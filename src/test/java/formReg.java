import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class formReg {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeAll
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void formFill() throws InterruptedException {
        driver.get("https://practice.qabrains.com/registration");

        driver.findElement(By.id("name")).sendKeys("Md Jahurul Islam");
        Thread.sleep(200);

        Select selectCountry = new Select(driver.findElement(By.id("country")));
        selectCountry.selectByVisibleText("Bangladesh");
        Thread.sleep(200);

        Select selectAccount = new Select(driver.findElement(By.id("account")));
        selectAccount.selectByVisibleText("Engineer");
        Thread.sleep(200);

        driver.findElement(By.id("email")).sendKeys("test@gmail.com");
        Thread.sleep(200);

        driver.findElement(By.id("password")).sendKeys("123456");
        Thread.sleep(200);

        driver.findElement(By.id("confirm_password")).sendKeys("123456");
        Thread.sleep(200);


        driver.findElement(By.cssSelector("[type='submit']")).click();



    }
}
