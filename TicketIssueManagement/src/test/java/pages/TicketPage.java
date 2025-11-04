package pages;

import core.DriverManager;
import core.FormUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class TicketPage extends BasePage {
    WebDriverWait driverWait;
    private static final Logger log = LogManager.getLogger(TicketPage.class);

    String filePath = Paths.get("src/test/resources/testdata/testfile.jpg").toAbsolutePath().toString();


    @FindBy(id = "btn-create-ticket")
    private WebElement ticketButton;

    @FindBy(id = "input-ticket-title")
    private WebElement titleField;

    @FindBy(id = "textarea-ticket-description")
    private WebElement descriptionFiled;

    @FindBy(id = "file-upload")
    private WebElement uploadFileButton;

    @FindBy(id = "btn-submit-ticket")
    private WebElement ticketSubmitButton;

    @FindBy(css = "[data-status='error']")
    private WebElement errorToast;

    @FindBy(css = "[data-status='success']")
    private WebElement successToast;

    @FindBy(css = "[class=\"chakra-text css-5r7b\"]")
    private WebElement textForm;

    @FindBy(css = "[class=\"chakra-text css-1vrcj2\"]")
    private  WebElement titleIssue;




    public TicketPage(WebDriver driver) {
        super(driver);
    }

    public void createTicket(String title, String description, String attachment){
        driverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement createTicketButton = driverWait.until(
                ExpectedConditions.
                        elementToBeClickable(
                                By.id("btn-create-ticket")));
        createTicketButton.click();

        titleField.sendKeys(title);
        driverWait = new WebDriverWait(driver, Duration.ofSeconds(2));

        descriptionFiled.sendKeys(description);
        uploadFileButton.sendKeys(attachment);

        System.out.println("ticket button" + ticketSubmitButton);
        driverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement closeAttachmentToast = driverWait.until(
                ExpectedConditions.visibilityOfElementLocated(
                                By.className("css-1pq15d")));

        System.out.println(closeAttachmentToast);
        closeAttachmentToast.click();

        System.out.println("ticket button" + ticketSubmitButton);
        driverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement ticketSubmit = driverWait.until(
                ExpectedConditions.
                        elementToBeClickable(
                                By.id("btn-submit-ticket")));


        ticketSubmit.click();

    }

    public void createTicket(String title, String description){
        driverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement createTicketButton = driverWait.until(
                ExpectedConditions.
                        elementToBeClickable(
                                By.id("btn-create-ticket")));
        createTicketButton.click();

        titleField.sendKeys(title);
        driverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        descriptionFiled.sendKeys(description);

        WebElement ticketSubmitBtn = driver.findElement(By.id("btn-submit-ticket"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", ticketSubmitBtn);

    }

    public void assertCreateTicketIsSucceed(){
      try{
          Assert.assertFalse(errorToast.isDisplayed());
          Assert.assertTrue(successToast.isDisplayed());
      } catch (Exception e) {
          System.out.println("error toast not displayed");
      }
        Assert.assertTrue(successToast.isDisplayed(),"ticket created successfuly");

        driverWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement titleText = driverWait.until(ExpectedConditions.visibilityOf(titleIssue));

        Assert.assertTrue(titleText.isDisplayed());

    }

    public void assertCreateTicketIsFailed(){

        try {
            Assert.assertTrue(errorToast.isDisplayed());
        } catch (Exception e) {
            System.out.println("toast not found");
        }

        Assert.assertTrue(textForm.isDisplayed());


    }




}
