package tests.auth;

import core.BaseTest;
import core.DriverManager;
import core.TestUtils;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData(){
         return TestUtils.getTestData("src/test/resources/testdata/testdata.xlsx", "wrong-login-data");
    }

    @Test
    public void testLogin(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("grace", "grace");
        loginPage.assertLoginIsSucceed();
    }

    @Test(dataProvider ="invalidLoginData")
    public void invalidLoginTest(String username, String password){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(username, password);

        loginPage.assertLoginIsFailed();

    }
    @Test
    public void blankLoginTest(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("","");

        loginPage.assertLoginIsFailed();
    }

}
