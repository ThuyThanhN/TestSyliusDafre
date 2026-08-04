package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test(description = "Verify login with valid username and password")
    public void CUS_Login_01(){
        driver.get(ConfigReader.get("baseUrl"));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                "shop@example.com",
                "sylius"
        );

        Assert.assertFalse(driver.getCurrentUrl().contains("/login"));
    }

    @Test(description = "Verify login with empty username")
    public void CUS_Login_02(){
        driver.get(ConfigReader.get("baseUrl"));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                "",
                "sylius"
        );

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test(description = "Verify login with empty password")
    public void CUS_Login_03(){
        driver.get(ConfigReader.get("baseUrl"));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                "shop@example.com",
                ""
        );

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test(description = "Verify login with empty username and password")
    public void CUS_Login_04(){
        driver.get(ConfigReader.get("baseUrl"));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                "",
                ""
        );

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test(description = "Verify login with invalid username")
    public void CUS_Login_05(){
        driver.get(ConfigReader.get("baseUrl"));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                "hihi@example.com",
                "sylius"
        );

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}