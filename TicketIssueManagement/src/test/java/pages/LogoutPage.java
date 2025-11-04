package pages;

import core.BaseTest;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.Assertion;

import java.time.Duration;

public class LogoutPage extends BasePage {
    WebDriverWait driverWait;

    @FindBy(id ="btn-open-navbar" )
    WebElement sideBar;

    @FindBy(id = "btn-logout")
    WebElement logoutButton;

    public LogoutPage(WebDriver driver){
        super(driver);
    }

    public void logoutUser(){
        driverWait = new WebDriverWait(driver,Duration.ofSeconds(5));
        WebElement sideNav = driverWait.until(
                ExpectedConditions.
                elementToBeClickable(sideBar));

        sideNav.click();
        logoutButton.click();
    }

}
