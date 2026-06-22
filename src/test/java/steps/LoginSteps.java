package steps;

import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import java.util.Map;
import java.util.List;

import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverHolder;

public class LoginSteps {

    private LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage(DriverHolder.get());
    }

    @Given("the user navigates to the Printables main page and bypasses the firewall")
    public void theUserNavigatesToPrintablesAndBypassesFirewall() {
        DriverHolder.get().get(ConfigReader.getProperty("url"));

        System.out.println("LOG: Esperando dinámicamente la carga de la Home (Bypass Firewall)...");
        WebDriverWait wait = new WebDriverWait(DriverHolder.get(), Duration.ofSeconds(45));

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[data-testid='user-login']")));
            System.out.println("LOG: ¡Home detectada! Procediendo a limpiar la pantalla.");
        } catch (Exception e) {
            System.out.println("LOG: Alerta: La Home tardó demasiado. Intentando refresco de emergencia...");
            DriverHolder.get().navigate().refresh();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[data-testid='user-login']")));
        }

        loginPage.manejarCookies();
        System.out.println("LOG: Cookies gestionadas de entrada.");
    }

    @When("the user enters valid credentials from the configuration file")
    public void theUserEntersValidCredentials() {
        loginPage.login(ConfigReader.getProperty("user"), ConfigReader.getProperty("pass"));
    }

    @Then("the system should validate that the login was successful")
    public void theSystemShouldValidateLoginSuccess() {
        Assertions.assertTrue(loginPage.esLoginExitoso(), "El login falló.");
    }

    @When("the user tries to login with incorrect credentials")
    public void theUserTriesToLoginWithIncorrectCredentials(DataTable dataTable) {
        loginPage.manejarCookies();
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        String emailFalso = data.get(0).get("email");
        String passwordFalsa = data.get(0).get("password");

        loginPage.login(emailFalso, passwordFalsa);
    }

    @Then("an error message should be displayed or access should be denied")
    public void anErrorMessageShouldBeDisplayed() {
        Assertions.assertFalse(loginPage.esLoginExitoso(), "Error: El sistema permitió el ingreso con datos falsos.");
    }
}