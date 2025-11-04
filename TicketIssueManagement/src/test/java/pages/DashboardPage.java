package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;




public class DashboardPage extends BasePage{
    WebDriverWait driverWait;

    @FindBy(id = "input-search-ticket")
    private WebElement searchBar;

    @FindBy(css = "[class=\"chakra-text css-1gu0mm2\"]")
    private WebElement ticketTitle;


    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void searchTicket(String keyword){

        driverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchTicketTitle = driverWait.until(
                ExpectedConditions.
                        visibilityOfElementLocated(By.id("input-search-ticket")
                                ));
        searchTicketTitle.sendKeys(keyword);
    }

    public void assertSearching(String keyword){

        driverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchTicketTitle = driverWait.until(
                ExpectedConditions.
                        visibilityOfElementLocated(By.cssSelector("[class=\"chakra-text css-1gu0mm2\"]"))
                        );
        try{
            Assert.assertTrue(searchTicketTitle.getText().contains(keyword));
        } catch (Exception e) {
            System.out.println("title is not found");
        }

        System.out.println(searchTicketTitle);

    }

}
