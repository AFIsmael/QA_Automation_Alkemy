package steps;

import io.cucumber.java.en.*;
import java.util.Map;
import pages.SearchPage;
import utils.CSVReader;
import utils.DriverHolder;

public class SearchSteps {

    private SearchPage searchPage;
    private Map<String, String> csvData = CSVReader.readTestData();

    public SearchSteps() {
        this.searchPage = new SearchPage(DriverHolder.get());
    }

    @When("the user searches for the model and applies advanced filters")
    public void theUserSearchesForModelAndAppliesFilters() {
        searchPage.buscar(csvData.get("searchTerm"));
        searchPage.aplicarFiltrosAvanzados();
    }

    @Then("the page should transition to the results list")
    public void thePageShouldTransitionToResults() {
        System.out.println("LOG: Filtros aplicados desde la clase SearchSteps.");
    }
}