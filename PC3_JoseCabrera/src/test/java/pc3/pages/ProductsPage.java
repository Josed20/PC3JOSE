package pc3.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import pc3.utils.WaitUtils;

import java.time.Duration;

public class ProductsPage extends BaseScreen {
    private static final By PRODUCTS_TITLE = By.xpath("//android.widget.TextView[@text='PRODUCTOS' or @text='PRODUCTS']");
    private static final By SORT_BUTTON = AppiumBy.accessibilityId("test-Modal Selector Button");
    private static final By SORT_PRICE_LOW_HIGH = By.xpath(
            "//android.widget.TextView[@text='Price (low to high)' or @text='Precio (menor a mayor)']"
    );
    private static final By FIRST_PRICE = By.xpath("(//android.widget.TextView[starts-with(@text, '$')])[1]");
    private static final By ADD_TO_CART = By.xpath(
            "//*[contains(@content-desc,'ADD TO CART') or contains(@content-desc,'AÑADIR') or contains(@content-desc,'AGREGAR')]"
    );
    private static final By CART_BUTTON = By.xpath(
            "//*[contains(@content-desc,'Cart') or contains(@content-desc,'Carrito')]"
    );
    private static final By CART_BADGE = By.xpath(
            "//*[contains(@content-desc,'Cart') or contains(@content-desc,'Carrito')]//android.widget.TextView"
    );

    public ProductsPage(AndroidDriver driver) {
        super(driver);
    }

    public String title() {
        return text(PRODUCTS_TITLE);
    }

    public ProductsPage sortByPriceLowToHigh() {
        tap(SORT_BUTTON);
        tap(SORT_PRICE_LOW_HIGH);
        WaitUtils.sleep(Duration.ofSeconds(1));
        return this;
    }

    public String firstVisiblePrice() {
        return text(FIRST_PRICE);
    }

    public ProductsPage openProduct(String productName) {
        WaitUtils.scrollToText(driver, productName);
        tap(By.xpath("//android.widget.TextView[@text='" + productName + "']"));
        return this;
    }

    public ProductsPage addCurrentProductToCart() {
        tap(ADD_TO_CART);
        return this;
    }

    public CartPage openCart() {
        tap(CART_BUTTON);
        return new CartPage(driver);
    }

    public String cartBadgeCount() {
        return text(CART_BADGE);
    }
}
