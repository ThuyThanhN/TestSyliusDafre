package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage {
    private final By searchInput = By.id("bitbag_elasticsearch_search_query");
    private final By searchButton = By.id("bitbag_elasticsearch_search_box_search");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    // Nhap tu khoa tim kiem
    public void enterKeyword(String keyword) {
        type(searchInput, keyword);
    }

    // Tim kiem bang phim Enter
    public void pressEnter() {
        find(searchInput).sendKeys(Keys.ENTER);
    }

    // Tim kiem bang bieu tuong search
    public void clickSearchButton() {
        click(searchButton);
    }

    public void search(String keyword) {
        enterKeyword(keyword);
        pressEnter();
    }

    public String getPageSource() {
        return driver.getPageSource();
    }
}