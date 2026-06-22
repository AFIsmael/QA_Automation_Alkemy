package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends BasePage {

    @FindBy(css = "input[type='search']")
    private WebElement txtSearch;

    @FindBy(xpath = "//a[contains(@class, 'svelte-pne4vc') and contains(., 'Free')]")
    private WebElement btnFilterFree;

    @FindBy(xpath = "//h6[contains(., 'License')]")
    private WebElement lblLicenseSection;

    @FindBy(xpath = "//div[h6[contains(.,'License')]]//button")
    private WebElement btnDropdownLicense;

    @FindBy(xpath = "//label[contains(@for, 'multi-select') and normalize-space()='Creative Commons — Attribution — Noncommercial']")
    private WebElement optLicenseNonCommercial;

    @FindBy(css = "div.filter-summary")
    private WebElement containerFilters;

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public void buscar(String termino) {
        escribir(txtSearch, termino);
        txtSearch.sendKeys(Keys.ENTER);
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("search"));
    }

    public void aplicarFiltrosAvanzados() {
        esperarYClick(btnFilterFree);
        scrollToElement(lblLicenseSection);
        esperarYClick(btnDropdownLicense);
        esperarYClick(optLicenseNonCommercial);
        driver.navigate().refresh();
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(txtSearch));
        System.out.println("LOG: Filtros avanzados aplicados con éxito. Página lista para el scroll.");
    }

    public void seleccionarModelo(String nombreModelo) {
        By selectorModelo = By.xpath("//a[contains(., '" + nombreModelo + "')]");

        System.out.println("LOG: Iniciando scroll dinámico buscando el modelo: " + nombreModelo);

        // Scroll dinamico
        boolean encontrado = false;
        for (int i = 0; i < 10; i++) { // Intenta scrollear hasta 10 veces hacia abajo
            try {
                if (driver.findElements(selectorModelo).size() > 0) {
                    encontrado = true;
                    break;
                }
                // Si no lo encuentra, mete un scroll manual hacia abajo para forzar la carga de la grilla
                org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
                js.executeScript("window.scrollBy(0, 800);");
                Thread.sleep(1000); // Pequeña pausa para que carguen las fotos nuevas de la grilla
            } catch (Exception e) {

            }
        }

        WebElement linkModelo = driver.findElement(selectorModelo);
        scrollToElement(linkModelo); // Tu función original para centrarlo
        clickJS(linkModelo);         // Tu clic por JS para asegurar el viaje

        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("model"));
        System.out.println("LOG: Navegación exitosa al detalle del modelo.");
    }
}