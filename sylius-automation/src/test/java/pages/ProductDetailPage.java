package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {
    private final By blueberriesProduct = By.xpath("//a[contains(.,'Blueberries')]");
    private final By productTitle = By.cssSelector("h1");
    private final By addToCartButton = By.xpath("//button[contains(.,'Add to cart')]");
    private final By cartBadge = By.cssSelector("span.cart-counter");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void openProduct() {
        jsClick(blueberriesProduct);
    }

    public boolean isProductDetailDisplayed() {
        return isDisplayed(productTitle);
    }

    public void addToCart() {
        String before = getCartQuantity();
        jsClick(addToCartButton);
        wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(cartBadge, before)));
    }

    public String getCartQuantity() {
        return find(cartBadge).getText();
    }
}