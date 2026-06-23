package pc3.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import pc3.utils.WaitUtils;

public class CheckoutPage extends BaseScreen {
    private static final By FIRST_NAME_ES = AppiumBy.accessibilityId("test-Nombre");
    private static final By FIRST_NAME_EN = AppiumBy.accessibilityId("test-First Name");
    private static final By LAST_NAME_ES = AppiumBy.accessibilityId("test-Apellido");
    private static final By LAST_NAME_EN = AppiumBy.accessibilityId("test-Last Name");
    private static final By POSTAL_CODE_ES = AppiumBy.accessibilityId("test-Código Postal");
    private static final By POSTAL_CODE_EN = AppiumBy.accessibilityId("test-Zip/Postal Code");
    private static final By CONTINUE_BUTTON = By.xpath(
            "//*[contains(@content-desc,'CONTINUE') or contains(@content-desc,'Continuar')]"
    );
    private static final By FINISH_BUTTON = By.xpath(
            "//*[contains(@content-desc,'FINISH') or contains(@content-desc,'Finalizar')]"
    );
    private static final By ERROR_MESSAGE = By.xpath(
            "//android.view.ViewGroup[@content-desc='test-Error message']/android.widget.TextView"
    );
    private static final By SUBTOTAL = By.xpath(
            "//android.widget.TextView[contains(@text,'Item total') or contains(@text,'Subtotal')]"
    );
    private static final By TAX = By.xpath(
            "//android.widget.TextView[contains(@text,'Tax') or contains(@text,'Impuestos')]"
    );
    private static final By TOTAL = By.xpath(
            "//android.widget.TextView[starts-with(@text,'Total') or contains(@text,'Total:')]"
    );
    private static final By COMPLETE_MESSAGE = By.xpath(
            "//android.widget.TextView[@text='Su orden ha sido procesada y llegara cuanto antes!'"
                    + " or @text='Your order has been dispatched, and will arrive just as fast as the pony can get there!']"
    );

    public CheckoutPage(AndroidDriver driver) {
        super(driver);
    }

    public CheckoutPage fillInformation(String firstName, String lastName, String postalCode) {
        type(firstName, FIRST_NAME_ES, FIRST_NAME_EN);
        type(lastName, LAST_NAME_ES, LAST_NAME_EN);
        type(postalCode, POSTAL_CODE_ES, POSTAL_CODE_EN);
        return this;
    }

    public CheckoutPage continueCheckout() {
        tap(CONTINUE_BUTTON, AppiumBy.accessibilityId("test-CONTINUE"));
        return this;
    }

    public CheckoutPage finishOrder() {
        if (!WaitUtils.tryScrollToText(driver, "FINISH")) {
            WaitUtils.tryScrollToText(driver, "Finalizar");
        }
        tap(FINISH_BUTTON, AppiumBy.accessibilityId("test-FINISH"));
        return this;
    }

    public String errorMessage() {
        return text(ERROR_MESSAGE);
    }

    public String subtotal() {
        return text(SUBTOTAL);
    }

    public String tax() {
        return text(TAX);
    }

    public String total() {
        return text(TOTAL);
    }

    public String completeMessage() {
        return text(COMPLETE_MESSAGE);
    }
}
