package config;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AppiumConfig {

    public static AndroidDriver driver;

    @BeforeMethod
    public void setup() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android")
                .setDeviceName("Pixel")
                .setPlatformVersion("8.0")
                .setAppPackage("com.telran.ilcarro")
                .setAppActivity(".SplashActivity")
                .setAutomationName("UiAutomator2")
                .setNewCommandTimeout(Duration.ofSeconds(3600));

        String url = "http://127.0.0.1:4723/";
        try {
            driver = new AndroidDriver(new URL(url), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Ошибка в URL сервера Appium", e);
        }
    }

    @AfterMethod(enabled = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
