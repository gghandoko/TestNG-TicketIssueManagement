package tests.auth;

import core.BaseTest;
import core.DriverManager;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.LogoutPage;

public class LogoutTest extends BaseTest {
    @Test
    public void logoutUserTest(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("grace","grace");

        LogoutPage logoutPage = new LogoutPage(DriverManager.getDriver());
        logoutPage.logoutUser();
    }

}
