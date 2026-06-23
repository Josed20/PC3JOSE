package pc3.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pc3.pages.ProductsPage;
import pc3.utils.TestData;

public class ProductTests extends BaseTest {
    @Test(description = "Escenario de exito: ordenar productos por precio menor a mayor")
    public void sortProductsByPriceLowToHigh() {
        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertEquals(productsPage.title(), TestData.PRODUCTS_TITLE);

        productsPage.sortByPriceLowToHigh();

        Assert.assertEquals(productsPage.firstVisiblePrice(), TestData.LOWEST_PRICE);
    }
}
