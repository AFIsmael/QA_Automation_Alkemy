package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ModelDetailPage extends BasePage {

    @FindBy(css = "a[data-testid='user-card']")
    private WebElement userCard;

    @FindBy(css = "button[data-testid='show-download-files']")
    private WebElement btnFilesTab;

    @FindBy(css = "button[data-testid='download-all-model']")
    private WebElement btnDownloadAll;

    public ModelDetailPage(WebDriver driver) {
        super(driver);
    }

    public String obtenerHrefAutor() {
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(userCard));
        return userCard.getAttribute("href").toLowerCase();
    }

    public void descargarArchivos() {
        esperarYClick(btnFilesTab);
        scrollToElement(btnDownloadAll);
        esperarYClick(btnDownloadAll);
    }
}