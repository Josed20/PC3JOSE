package pc3.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CartPage extends BaseScreen {
    private static final By CHECKOUT_BUTTON = By.xpath(
            "//*[contains(@content-desc,'CHECKOUT') or contains(@content-desc,'Checkout') or contains(@content-desc,'FINALIZAR')]"
    );

    public CartPage(AndroidDriver driver) {
        super(driver);
    }

    public boolean hasProduct(String productName) {
        return visible(By.xpath("//android.widget.TextView[@text='" + productName + "']")).isDisplayed();
    }

    public CheckoutPage checkout() {
        tap(CHECKOUT_BUTTON, AppiumBy.accessibilityId("test-CHECKOUT"));
        return new CheckoutPage(driver);
    }
}
