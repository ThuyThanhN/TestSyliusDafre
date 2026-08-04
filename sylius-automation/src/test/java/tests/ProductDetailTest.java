package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CustomerLoginPage;
import pages.ProductPage;

public class ProductTest extends BaseTest {
    @Test(description = "Verify product detail")
    public void PRODUCT_01() {
        driver.get(ConfigReader.get("baseUrl"));

        CustomerLoginPage login = new CustomerLoginPage(driver);

        login.login(
                "shop@example.com",
                "sylius"
        );

        driver.get(ConfigReader.get("baseUrl"));
        ProductPage product = new ProductPage(driver);
        product.openProduct();
        Assert.assertTrue(product.isProductDetailDisplayed());
    }

    @Test(description = "Add product to cart")
    public void PRODUCT_02() {
        driver.get(ConfigReader.get("baseUrl"));
        CustomerLoginPage login = new CustomerLoginPage(driver);
        login.login(
                "shop@example.com",
                "sylius"
        );

        driver.get(ConfigReader.get("baseUrl"));
        ProductPage product = new ProductPage(driver);
        product.openProduct();

        String before = product.getCartQuantity();
        product.addToCart();
        String after = product.getCartQuantity();

        Assert.assertEquals(Integer.parseInt(after), Integer.parseInt(before) + 1);
    }
}