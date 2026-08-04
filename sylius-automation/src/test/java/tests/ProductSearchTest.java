package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SearchPage;

public class SearchTest extends BaseTest {
    @Test(description = "Search with full product name")
    public void SEARCH_01() {
        driver.get(ConfigReader.get("baseUrl"));
        SearchPage page = new SearchPage(driver);
        page.search("Timberline Artisan Ciabatta Bread");

        Assert.assertTrue(page.getPageSource().contains("Timberline Artisan Ciabatta Bread"));
    }

    @Test(description = "Search with partial product name")
    public void SEARCH_02() {
        driver.get(ConfigReader.get("baseUrl"));
        SearchPage page = new SearchPage(driver);
        page.search("Artisan");

        Assert.assertTrue(page.getPageSource().contains("Artisan"));
    }

    @Test(description = "Search nonexistent product")
    public void SEARCH_03() {
        driver.get(ConfigReader.get("baseUrl"));
        SearchPage page = new SearchPage(driver);
        page.search("Samsung Galaxy S25");

        Assert.assertFalse(page.getPageSource().contains("Samsung Galaxy S25"));
    }

    @Test(description = "Search with empty keyword")
    public void SEARCH_04() {
        driver.get(ConfigReader.get("baseUrl"));
        SearchPage page = new SearchPage(driver);
        page.search("");

        Assert.assertTrue(driver.getCurrentUrl().contains("search"));
    }
}