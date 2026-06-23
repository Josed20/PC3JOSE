package pc3.drivers;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;

public final class DriverManager {
    private static AndroidDriver driver;

    private DriverManager() {
    }

    public static AndroidDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private static AndroidDriver createDriver() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        capabilities.setCapability("appium:deviceName", value("DEVICE_NAME", "moto g22"));

        String platformVersion = value("PLATFORM_VERSION", "");
        if (!platformVersion.isBlank()) {
            capabilities.setCapability("appium:platformVersion", platformVersion);
        }

        capabilities.setCapability("appium:app", appPath());
        capabilities.setCapability("appium:appPackage", "com.swaglabsmobileapp");
        capabilities.setCapability("appium:appActivity", "com.swaglabsmobileapp.MainActivity");
        capabilities.setCapability("appium:noReset", false);
        capabilities.setCapability("appium:autoGrantPermissions", true);
        capabilities.setCapability("appium:newCommandTimeout", 120);

        try {
            return new AndroidDriver(new URL(value("APPIUM_URL", "http://127.0.0.1:4723")), capabilities);
        } catch (MalformedURLException error) {
            throw new IllegalArgumentException("Invalid APPIUM_URL", error);
        }
    }

    private static String appPath() {
        String defaultPath = Path.of(
                "src",
                "test",
                "resources",
                "apps",
                "Android.SauceLabs.Mobile.Sample.app.2.7.0.apk"
        ).toAbsolutePath().toString();
        return value("APP_PATH", defaultPath);
    }

    private static String value(String key, String defaultValue) {
        String property = System.getProperty(key);
        if (property != null && !property.isBlank()) {
            return property;
        }

        String environment = System.getenv(key);
        if (environment != null && !environment.isBlank()) {
            return environment;
        }

        return defaultValue;
    }
}
