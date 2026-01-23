package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class EcommerceTest extends BaseTest {

    @Test
    public void ecommerceEndToEndTest() {

        LoginPage login = new LoginPage(driver);
        login.login(
                prop.getProperty("username"),
                prop.getProperty("password")
        );

        ProductsPage products = new ProductsPage(driver);
        products.addProductToCart();
        products.goToCart();

        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.isItemPresent(),
                "Product not added to cart!");
    }
}
