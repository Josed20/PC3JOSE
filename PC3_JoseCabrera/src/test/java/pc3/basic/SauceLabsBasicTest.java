package pc3.basic;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pc3.utils.TestData;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;

public class SauceLabsBasicTest {
    private AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        capabilities.setCapability("appium:deviceName", value("DEVICE_NAME", "moto g22"));
        capabilities.setCapability("appium:platformVersion", value("PLATFORM_VERSION", "12"));
        capabilities.setCapability("appium:app", value("APP_PATH", defaultAppPath()));
        capabilities.setCapability("appium:appPackage", "com.swaglabsmobileapp");
        capabilities.setCapability("appium:appActivity", "com.swaglabsmobileapp.MainActivity");
        capabilities.setCapability("appium:noReset", false);
        capabilities.setCapability("appium:autoGrantPermissions", true);

        driver = new AndroidDriver(new URL(value("APPIUM_URL", "http://127.0.0.1:4723")), capabilities);
    }

    @Test(description = "Exito: ordenar productos por precio menor a mayor")
    public void sortProductsByPriceLowToHigh() {
        login(TestData.STANDARD_USER, TestData.PASSWORD);
        Assert.assertEquals(text(By.xpath("//android.widget.TextView[@text='PRODUCTOS' or @text='PRODUCTS']")), TestData.PRODUCTS_TITLE);

        tap(AppiumBy.accessibilityId("test-Modal Selector Button"));
        tap(By.xpath("//android.widget.TextView[@text='Price (low to high)' or @text='Precio (menor a mayor)']"));

        Assert.assertEquals(text(By.xpath("(//android.widget.TextView[starts-with(@text, '$')])[1]")), TestData.LOWEST_PRICE);
    }

    @Test(description = "Exito: checkout completo con un producto")
    public void completeCheckoutWithOneProduct() {
        login(TestData.STANDARD_USER, TestData.PASSWORD);
        addProductFromDetail(TestData.PRODUCT_BIKE_LIGHT);

        Assert.assertEquals(text(By.xpath("//*[contains(@content-desc,'Cart') or contains(@content-desc,'Carrito')]//android.widget.TextView")), "1");

        tap(By.xpath("//*[contains(@content-desc,'Cart') or contains(@content-desc,'Carrito')]"));
        Assert.assertEquals(visible(By.xpath("//android.widget.TextView[@text='" + TestData.PRODUCT_BIKE_LIGHT + "']")).isDisplayed(), true);

        tap(By.xpath("//*[contains(@content-desc,'CHECKOUT') or contains(@content-desc,'Checkout') or contains(@content-desc,'FINALIZAR')]"));
        type(TestData.FIRST_NAME, AppiumBy.accessibilityId("test-Nombre"), AppiumBy.accessibilityId("test-First Name"));
        type(TestData.LAST_NAME, AppiumBy.accessibilityId("test-Apellido"), AppiumBy.accessibilityId("test-Last Name"));
        type(TestData.POSTAL_CODE, AppiumBy.accessibilityId("test-Código Postal"), AppiumBy.accessibilityId("test-Zip/Postal Code"));
        tap(By.xpath("//*[contains(@content-desc,'CONTINUE') or contains(@content-desc,'Continuar')]"));

        Assert.assertEquals(text(By.xpath("//android.widget.TextView[starts-with(@text,'Total') or contains(@text,'Total:')]")).contains("$"), true);

        tryScrollToText("FINISH");
        tryScrollToText("Finalizar");
        tap(By.xpath("//*[contains(@content-desc,'FINISH') or contains(@content-desc,'Finalizar')]"));

        Assert.assertEquals(text(By.xpath("//android.widget.TextView[@text='" + TestData.ORDER_COMPLETE_MESSAGE + "']")), TestData.ORDER_COMPLETE_MESSAGE);
    }

    @Test(description = "No exito: usuario bloqueado")
    public void lockedOutUserShowsError() {
        login(TestData.LOCKED_OUT_USER, TestData.PASSWORD);

        Assert.assertEquals(errorMessage(), TestData.LOCKED_OUT_ERROR);
    }

    @Test(description = "No exito: checkout sin codigo postal")
    public void checkoutRequiresPostalCode() {
        login(TestData.STANDARD_USER, TestData.PASSWORD);
        addProductFromDetail(TestData.PRODUCT_ONESIE);

        tap(By.xpath("//*[contains(@content-desc,'Cart') or contains(@content-desc,'Carrito')]"));
        tap(By.xpath("//*[contains(@content-desc,'CHECKOUT') or contains(@content-desc,'Checkout') or contains(@content-desc,'FINALIZAR')]"));
        type(TestData.FIRST_NAME, AppiumBy.accessibilityId("test-Nombre"), AppiumBy.accessibilityId("test-First Name"));
        type(TestData.LAST_NAME, AppiumBy.accessibilityId("test-Apellido"), AppiumBy.accessibilityId("test-Last Name"));
        type("", AppiumBy.accessibilityId("test-Código Postal"), AppiumBy.accessibilityId("test-Zip/Postal Code"));
        tap(By.xpath("//*[contains(@content-desc,'CONTINUE') or contains(@content-desc,'Continuar')]"));

        Assert.assertEquals(errorMessage(), TestData.POSTAL_CODE_REQUIRED_ERROR);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void login(String username, String password) {
        type(username, AppiumBy.accessibilityId("test-Usuario"), AppiumBy.accessibilityId("test-Username"));
        type(password, AppiumBy.accessibilityId("test-Contraseña"), AppiumBy.accessibilityId("test-Password"));
        tap(AppiumBy.accessibilityId("test-LOGIN"));
    }

    private void addProductFromDetail(String productName) {
        scrollToText(productName);
        tap(By.xpath("//android.widget.TextView[@text='" + productName + "']"));
        tap(By.xpath("//*[contains(@content-desc,'ADD TO CART') or contains(@content-desc,'AÑADIR') or contains(@content-desc,'AGREGAR')]"));
    }

    private String errorMessage() {
        return text(By.xpath("//android.view.ViewGroup[@content-desc='test-Error message']/android.widget.TextView"));
    }

    private WebElement visible(By... locators) {
        long end = System.currentTimeMillis() + Duration.ofSeconds(12).toMillis();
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
            sleep(300);
        }
        throw new NoSuchElementException("Element not visible", lastError);
    }

    private void tap(By... locators) {
        visible(locators).click();
    }

    private void type(String value, By... locators) {
        WebElement element = visible(locators);
        element.clear();
        if (value != null && !value.isEmpty()) {
            element.sendKeys(value);
        }
    }

    private String text(By... locators) {
        return visible(locators).getText();
    }

    private void scrollToText(String text) {
        String selector = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";
        driver.findElement(AppiumBy.androidUIAutomator(selector));
    }

    private void tryScrollToText(String text) {
        try {
            scrollToText(text);
        } catch (NoSuchElementException ignored) {
        }
    }

    private void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(error);
        }
    }

    private String defaultAppPath() {
        return Path.of(
                "src",
                "test",
                "resources",
                "apps",
                "Android.SauceLabs.Mobile.Sample.app.2.7.0.apk"
        ).toAbsolutePath().toString();
    }

    private String value(String key, String defaultValue) {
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
