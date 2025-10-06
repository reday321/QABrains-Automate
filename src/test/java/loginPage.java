import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class loginPage {

    WebDriver driver;

    @BeforeAll
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Test
    @Order(1)
    public void formFillUp() throws InterruptedException {
        driver.get("https://practice.qabrains.com/");
        driver.findElement(By.id("email")).sendKeys("qa_testers@qabrains.com");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.cssSelector("[type='submit']")).click();

    }

    @Test
    @Order(2)
    public void comment() {
        driver.get("https://practice.qabrains.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement textArea2 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("textarea[placeholder='Write Comment...']"))
        );
        textArea2.sendKeys("Another test comment");
        driver.findElement(By.cssSelector("[type='submit']")).click();
    }

}
