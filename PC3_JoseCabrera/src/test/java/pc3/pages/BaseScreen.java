package pc3.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pc3.utils.WaitUtils;

public abstract class BaseScreen {
    protected final AndroidDriver driver;

    protected BaseScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    protected WebElement visible(By... locators) {
        return WaitUtils.findVisible(driver, locators);
    }

    protected void tap(By... locators) {
        WaitUtils.tap(driver, locators);
    }

    protected void type(String value, By... locators) {
        WaitUtils.type(driver, value, locators);
    }

    protected String text(By... locators) {
        return visible(locators).getText();
    }
}
