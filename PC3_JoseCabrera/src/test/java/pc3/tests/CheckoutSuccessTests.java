package pc3.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pc3.pages.CartPage;
import pc3.pages.CheckoutPage;
import pc3.pages.ProductsPage;
import pc3.utils.TestData;

public class CheckoutSuccessTests extends BaseTest {
    @Test(description = "Escenario de exito: agregar producto y completar checkout")
    public void completeCheckoutWithOneProduct() {
        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.openProduct(TestData.PRODUCT_BIKE_LIGHT)
                .addCurrentProductToCart();

        Assert.assertEquals(productsPage.cartBadgeCount(), "1");

        CartPage cartPage = productsPage.openCart();
        Assert.assertEquals(cartPage.hasProduct(TestData.PRODUCT_BIKE_LIGHT), true);

        CheckoutPage checkoutPage = cartPage.checkout()
                .fillInformation(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.POSTAL_CODE)
                .continueCheckout();

        Assert.assertEquals(checkoutPage.subtotal().contains("$"), true);
        Assert.assertEquals(checkoutPage.tax().contains("$"), true);
        Assert.assertEquals(checkoutPage.total().contains("$"), true);

        checkoutPage.finishOrder();

        Assert.assertEquals(checkoutPage.completeMessage(), TestData.ORDER_COMPLETE_MESSAGE);
    }
}
