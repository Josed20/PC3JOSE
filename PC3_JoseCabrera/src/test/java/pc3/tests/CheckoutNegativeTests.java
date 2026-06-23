package pc3.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pc3.pages.CheckoutPage;
import pc3.pages.ProductsPage;
import pc3.utils.TestData;

public class CheckoutNegativeTests extends BaseTest {
    @Test(description = "Escenario de no exito: checkout sin codigo postal")
    public void checkoutRequiresPostalCode() {
        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);

        CheckoutPage checkoutPage = new ProductsPage(driver)
                .openProduct(TestData.PRODUCT_ONESIE)
                .addCurrentProductToCart()
                .openCart()
                .checkout()
                .fillInformation(TestData.FIRST_NAME, TestData.LAST_NAME, "")
                .continueCheckout();

        Assert.assertEquals(checkoutPage.errorMessage(), TestData.POSTAL_CODE_REQUIRED_ERROR);
    }
}
