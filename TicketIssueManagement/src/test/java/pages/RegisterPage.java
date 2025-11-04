package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class RegisterPage extends BasePage{
    public  RegisterPage(WebDriver driver){
        super(driver);

    }
    @FindBy(id = "link-register")
    WebElement registerlink;

    @FindBy(id = "input-name-register")
    WebElement usernameField;

    @FindBy(id = "input-email-register")
    WebElement emailField;

    @FindBy(id = "btn-register")
    WebElement registerButton;

    @FindBy(css = "[data-status='error']")
    private WebElement errorToast;

    @FindBy(css = "[data-status='success']")
    private WebElement successToast;

    public void register(String username, String email){
        registerlink.click();
        usernameField.sendKeys(username);
        emailField.sendKeys(email);
        registerButton.click();
    }

    public void registerFailed(){
        Assert.assertTrue(errorToast.isDisplayed());
    }

    public void registerSucceed(){
        Assert.assertTrue(successToast.isDisplayed());
    }
}
