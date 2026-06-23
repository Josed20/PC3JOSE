package pc3.utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public final class WaitUtils {
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(12);
    private static final Duration POLL_INTERVAL = Duration.ofMillis(300);

    private WaitUtils() {
    }

    public static WebElement findVisible(AndroidDriver driver, By... locators) {
        long end = System.currentTimeMillis() + DEFAULT_TIMEOUT.toMillis();
        NoSuchElementException lastError = null;

        while (System.currentTimeMillis() < end) {
            for (By locator : locators) {
                try {
                    WebElement element = driver.findElement(locator);
                    if (element.isDisplayed()) {
                        return element;
                    }
                } catch (NoSuchElementException error) {
                    lastError = error;
                }
            }
            sleep(POLL_INTERVAL);
        }

        throw new NoSuchElementException("No visible element found for locators: " + java.util.Arrays.toString(locators), lastError);
    }

    public static void tap(AndroidDriver driver, By... locators) {
        findVisible(driver, locators).click();
    }

    public static void type(AndroidDriver driver, String value, By... locators) {
        WebElement element = findVisible(driver, locators);
        element.clear();
        if (value != null && !value.isEmpty()) {
            element.sendKeys(value);
        }
    }

    public static void scrollToText(AndroidDriver driver, String text) {
        String selector = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";
        driver.findElement(AppiumBy.androidUIAutomator(selector));
    }

    public static boolean tryScrollToText(AndroidDriver driver, String text) {
        try {
            scrollToText(driver, text);
            return true;
        } catch (NoSuchElementException error) {
            return false;
        }
    }

    public static void sleep(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting", error);
        }
    }
}
