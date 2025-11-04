package tests;

import core.BaseTest;
import core.DriverManager;
import core.FormUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.TicketPage;

import java.nio.file.Paths;


public class TicketCreationTest extends BaseTest {
    String title = FormUtils.generateTitle();
    String description = FormUtils.generateDescriptions();
    String fileAttachment = FormUtils.generateFile();
    String maxSizeFile = FormUtils.generateBigSizeFile();

    @Test
    public void createTicketTest(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("grace", "grace");

        TicketPage ticketPage =new TicketPage(DriverManager.getDriver());
        ticketPage.createTicket(title,description);

        ticketPage.assertCreateTicketIsSucceed();

    }

    @Test
    public void createTicketWithBlankTitleTest(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("grace", "grace");

        TicketPage ticketPage =new TicketPage(DriverManager.getDriver());
        ticketPage.createTicket("",description);

        ticketPage.assertCreateTicketIsFailed();
    }

    @Test
    public void createTicketWithBlankDescriptionTest(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("grace", "grace");

        TicketPage ticketPage =new TicketPage(DriverManager.getDriver());
        ticketPage.createTicket(title,"");

        ticketPage.assertCreateTicketIsSucceed();

    }
    @Test
    public void createTicketWithAttachmentTest(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("grace", "grace");

        TicketPage ticketPage =new TicketPage(DriverManager.getDriver());
        ticketPage.createTicket(title,description,fileAttachment);

        ticketPage.assertCreateTicketIsSucceed();
    }
    @Test
    public void createTicketWithMaxSizeAttachmentTest(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("grace", "grace");

        TicketPage ticketPage =new TicketPage(DriverManager.getDriver());
        ticketPage.createTicket(title,description,maxSizeFile);

        ticketPage.assertCreateTicketIsFailed();
    }


}
