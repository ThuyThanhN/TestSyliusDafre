package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By loginMenuButton = By.xpath("//button[normalize-space()='Login']");
    private final By customerLink = By.linkText("As customer");
    private final By usernameInput = By.id("_username");
    private final By passwordInput = By.id("_password");
    private final By loginButton = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
      super(driver);
    }

    // Mo trang dang nhap
    public void openLoginPage() {
        click(loginMenuButton);
        click(customerLink);
    }

    // Nhap ten dang nhap
    public void enterUsername(String username){
        type(usernameInput, username);
    }

    // Nhap mat khau
    public void enterPassword(String password){
        type(passwordInput, password);
    }

    // Nhan nut dang nhap
    public void clickLogin() {
        jsClick(loginButton);
    }

    // Dang nhap he thong
    public void login(String username, String password){
        openLoginPage();
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}