package tests;

import org.junit.jupiter.api.*;
import pages.LoginPage;
import pages.SearchPage;
import pages.ModelDetailPage;
import utils.ConfigReader;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DescargaModelosPOMTest extends BaseTest {

    private LoginPage loginPage;
    private SearchPage searchPage;
    private ModelDetailPage detailPage;

    @BeforeEach
    void initPages() {
        loginPage = new LoginPage(driver);
        searchPage = new SearchPage(driver);
        detailPage = new ModelDetailPage(driver);
    }

    @Test
    @Order(1)
    void test_FlujoDescargaCompleto() {
        driver.get(ConfigReader.getProperty("url"));

        System.out.println("LOG: Tenés 45s para pasar el firewall...");
        try { Thread.sleep(30000); } catch (InterruptedException e) {}

        org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30));
        try {
            System.out.println("LOG: Esperando que cargue la Home...");
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(org.openqa.selenium.By.cssSelector("button[data-testid='user-login']")));
            System.out.println("LOG: ¡Home detectada! El robot retoma el control.");
        } catch (Exception e) {
            System.out.println("LOG: La Home no cargó a tiempo, reintentando refresco...");
            driver.navigate().refresh();
        }

        loginPage.manejarCookies();
        loginPage.login(ConfigReader.getProperty("user"), ConfigReader.getProperty("pass"));
        Assertions.assertTrue(loginPage.esLoginExitoso(), "El login falló.");

        searchPage.buscar(ConfigReader.getProperty("search_term"));
        searchPage.aplicarFiltrosAvanzados();


        searchPage.seleccionarModelo(ConfigReader.getProperty("model_name"));

        String expectedUser = ConfigReader.getProperty("target_user").replace("@", "").trim().toLowerCase();
        String actualUserHref = detailPage.obtenerHrefAutor();

        Assertions.assertTrue(actualUserHref.contains(expectedUser), "Seguridad: El autor no coincide.");

        detailPage.descargarArchivos();
        System.out.println("✅ LOG: Descarga iniciada exitosamente.");
        System.out.println("Esperando finalización.");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("✅ LOG: Test finalizado con éxito.");
    }
}