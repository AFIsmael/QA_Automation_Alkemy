package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(css = "button[data-cky-tag='accept-button']")
    private WebElement btnCookies;

    @FindBy(css = "button[data-testid='user-login']")
    private WebElement btnLoginHome;

    @FindBy(id = "id_email")
    private WebElement txtEmail;

    @FindBy(id = "id_password")
    private WebElement txtPassword;

    @FindBy(xpath = "//button[@type='submit' and contains(., 'Log in')]")
    private WebElement btnSubmit;

    @FindBy(css = "button[data-testid='user-avatar']")
    private WebElement userAvatar;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void manejarCookies() {
        try {
            esperarYClick(btnCookies);
            System.out.println("LOG: Cookies aceptadas.");
        } catch (Exception e) {
            System.out.println("LOG: No se detectó cartel de cookies.");
        }
    }

    public void login(String user, String pass) {
        esperarYClick(btnLoginHome);
        escribir(txtEmail, user);
        escribir(txtPassword, pass);
        btnSubmit.click();
    }

    public boolean esLoginExitoso() {
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(userAvatar));
            return userAvatar.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}