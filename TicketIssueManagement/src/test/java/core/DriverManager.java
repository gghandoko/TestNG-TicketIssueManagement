package core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static void initDriver(String browser){
        WebDriver webDriver = null;
        switch (browser.toLowerCase()){
            case "chrome" ->{
                    WebDriverManager.chromedriver().setup();
                    webDriver = new ChromeDriver();
            }
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                webDriver = new FirefoxDriver();
            }
        }
        driver.set(webDriver);

    }

    public  static WebDriver getDriver(){
        return driver.get();
    }

    public static void quitDriver(){
        System.out.println("=== Teardown is executed ===");
        try {
            Thread.sleep(5000); // wait 5 secs before close
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (driver.get() != null){
            driver.get().quit();
            driver.remove();
        }
    }
}
