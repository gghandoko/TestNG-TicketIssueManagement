package tests;

import core.BaseTest;
import core.DriverManager;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class DashboardUtilityTest extends BaseTest {
    @Test
    public void searchTitleTest(){
        String keyword = "Ggmadz";
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("grace", "grace");

        DashboardPage dashboardPage = new DashboardPage(DriverManager.getDriver());
        dashboardPage.searchTicket(keyword);
        dashboardPage.assertSearching(keyword);
    }


}
