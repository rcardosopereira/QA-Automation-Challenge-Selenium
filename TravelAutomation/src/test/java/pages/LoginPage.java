package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="email")
    private WebElement emailInput;

    @FindBy(id="password")
    private WebElement passwordInput;

    @FindBy(xpath="//form[@id='login-form']/div[4]/button/span")
    private WebElement loginButton;

    @FindBy(xpath="//div[contains(@class,'alert')]")
    private WebElement alertMessage;

    public void enterEmail(String email){
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password){
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLogin(){
        loginButton.click();
    }

    public String getAlertMessage(){
        return alertMessage.getText();
    }
}