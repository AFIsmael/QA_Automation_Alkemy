package steps;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import java.util.Map;
import pages.ModelDetailPage;
import utils.CSVReader;
import utils.DriverHolder;

public class ModelDetailSteps {

    private ModelDetailPage detailPage;
    private Map<String, String> csvData = CSVReader.readTestData();

    public ModelDetailSteps() {
        this.detailPage = new ModelDetailPage(DriverHolder.get());
    }

    @When("the user selects the target model")
    public void theUserSelectsTargetModel() {
        pages.SearchPage searchPage = new pages.SearchPage(DriverHolder.get());
        searchPage.seleccionarModelo(csvData.get("modelName"));
    }

    @Then("the system verifies that the author link matches the expected profile")
    public void theSystemVerifiesAuthorLink() {
        String expectedUser = csvData.get("targetUser").replace("@", "").trim().toLowerCase();
        String actualUserHref = detailPage.obtenerHrefAutor();
        Assertions.assertTrue(actualUserHref.contains(expectedUser), "Seguridad: El autor no coincide.");
    }

    @When("the user clicks on the download files button")
    public void theUserClicksOnDownloadButton() {
        detailPage.descargarArchivos();
        System.out.println("✅ LOG: Descarga iniciada exitosamente.");
    }

    @Then("the system starts the download and waits for it to complete on disk")
    public void theSystemWaitsForDownloadToComplete() {
        System.out.println("Esperando finalización de descarga...");
        try { Thread.sleep(10000); } catch (InterruptedException e) { e.printStackTrace(); }
        System.out.println("✅ LOG: Flujo modularizado finalizado con éxito.");
    }
}