package pc3.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage extends BaseScreen {
    private static final By USERNAME_ES = AppiumBy.accessibilityId("test-Usuario");
    private static final By USERNAME_EN = AppiumBy.accessibilityId("test-Username");
    private static final By PASSWORD_ES = AppiumBy.accessibilityId("test-Contraseña");
    private static final By PASSWORD_EN = AppiumBy.accessibilityId("test-Password");
    private static final By LOGIN_BUTTON = AppiumBy.accessibilityId("test-LOGIN");
    private static final By ERROR_MESSAGE = By.xpath(
            "//android.view.ViewGroup[@content-desc='test-Error message']/android.widget.TextView"
    );

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    public LoginPage login(String username, String password) {
        type(username, USERNAME_ES, USERNAME_EN);
        type(password, PASSWORD_ES, PASSWORD_EN);
        tap(LOGIN_BUTTON);
        return this;
    }

    public String errorMessage() {
        return text(ERROR_MESSAGE);
    }
}
