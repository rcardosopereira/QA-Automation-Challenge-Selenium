package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    void setup(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.phptravels.net/login");
        loginPage = new LoginPage(driver);
    }

    @Test
    void validLoginTest(){
        loginPage.enterEmail("user@phptravels.com");
        loginPage.enterPassword("demouser");
        loginPage.clickLogin();

        assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test
    void invalidPasswordTest(){
        loginPage.enterEmail("wrong-user@phptravels.com");
        loginPage.enterPassword("wrongPassword");
        loginPage.clickLogin();

        assertTrue(loginPage.getAlertMessage().contains("Invalid"));
    }

    @Test
    void emptyFieldsTest(){
        loginPage.clickLogin();
        assertTrue(driver.getPageSource().contains("required"));
    }

    @AfterEach
    void tearDown(){
        driver.quit();
    }
}