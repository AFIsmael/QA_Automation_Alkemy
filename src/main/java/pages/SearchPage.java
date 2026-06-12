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
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(containerFilters));
    }

    public void seleccionarModelo(String nombreModelo) {
        WebElement linkModelo = driver.findElement(By.xpath("//a[contains(., '" + nombreModelo + "')]"));
        scrollToElement(linkModelo);
        clickJS(linkModelo);
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("model"));
    }
}