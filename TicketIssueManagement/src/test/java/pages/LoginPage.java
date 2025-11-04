package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.Assertion;

import java.time.Duration;

public class LoginPage extends BasePage{
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    @FindBy(id="input-email-login")
    private WebElement usernameInput;

    @FindBy(id="input-password-login")
    private  WebElement passwordInput;

    @FindBy(id="btn-login")
    private WebElement loginButton;

    @FindBy(css = "[data-status='error']")
    private WebElement errorToast;

    @FindBy(css = "[class=\"chakra-text css-oqyjp1\"]")
    private WebElement welcomeText;

    @FindBy(css = "[class=\"chakra-text css-190qczf\"]")
    private WebElement loginText;

    public  LoginPage(WebDriver driver){
        super(driver);

    }


    public void login(String username, String password){
        log.info("login with username: {}", username);
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);

        loginButton.click();

    }

    public void assertLoginIsFailed(){
        try{
            Assert.assertTrue(errorToast.isDisplayed());
            Assert.assertEquals(errorToast.getText(),"Invalid Credentials");
        } catch (Exception e) {
            System.out.println("toast is not displayed");
        }
        Assert.assertTrue(loginText.isDisplayed());




    }

    public void assertLoginIsSucceed(){
        WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofSeconds(4));
        WebElement WelcomeText = driverWait.until(
                ExpectedConditions.
                        visibilityOfElementLocated(By.cssSelector("[class=\"chakra-text css-oqyjp1\"]")));
        Assert.assertTrue(WelcomeText.isDisplayed());
        Assert.assertEquals(WelcomeText.getText(),"Active Issue");

    }

}
