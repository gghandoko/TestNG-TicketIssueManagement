package tests;

import core.BaseTest;
import core.DriverManager;
import org.testng.annotations.Test;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    @Test
    public void registerUserTest(){
        RegisterPage registerPage = new RegisterPage(DriverManager.getDriver());
        registerPage.register("gracias", "gracegrace@mail.com");

        registerPage.registerSucceed();
    }
    @Test
    public void registerUserTestWithInvalidEmail(){
        RegisterPage registerPage = new RegisterPage(DriverManager.getDriver());
        registerPage.register("gracias", "gracegrace.com");

        registerPage.registerFailed();

    }
}
