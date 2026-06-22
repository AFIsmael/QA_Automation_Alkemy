package utils;

import org.openqa.selenium.WebDriver;

public class DriverHolder {
    private static WebDriver driver;

    public static WebDriver get() {
        return driver;
    }

    public static void set(WebDriver driverInstance) {
        driver = driverInstance;
    }
}
