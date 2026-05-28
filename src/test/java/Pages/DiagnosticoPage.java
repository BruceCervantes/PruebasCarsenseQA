package Pages;

import Utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object Model — Módulo: Diagnóstico IA (diagnostico.php)
 *
 * Encapsula los elementos de la página de diagnóstico de CarSense:
 * barra de búsqueda, filtros, botón de análisis y resultados.
 *
 * NOTA: Mantiene el nombre TiendaPage.java por compatibilidad con el
 * classpath Maven, pero representa el módulo de Diagnóstico de CarSense.
 */
public class DiagnosticoPage {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public static final String DIAGNOSTICO_URL = "http://localhost/Carsense/diagnostico.php";

    // ---- Localizadores ----
    private final By inputDiagnosis  = By.id("diag-input");
    private final By btnAnalizar     = By.id("analyze-btn");
    private final By btnClearInput   = By.id("clear-input");
    private final By filterBtn       = By.id("mobile-filter-btn");
    private final By analyzeLabel    = By.id("analyze-label");
    private final By spinner         = By.id("analyze-spinner");
    private final By resultadosItems = By.cssSelector(".diag-result-card, .result-card");
    private final By tituloPagina    = By.cssSelector("h1.diag-search-title");

    public DiagnosticoPage(WebDriver driver) {
        this.driver    = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void navigateTo() {
        driver.get(DIAGNOSTICO_URL);
    }

    /** Verifica que la barra de búsqueda del diagnóstico esté visible. */
    public boolean isDiagnosticoLoaded() {
        try {
            return waitUtils.waitForVisible(inputDiagnosis).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Escribe un síntoma en el campo de búsqueda. */
    public void escribirSintoma(String sintoma) {
        WebElement input = waitUtils.waitForVisible(inputDiagnosis);
        input.clear();
        input.sendKeys(sintoma);
    }

    /** Hace clic en el botón Analizar. */
    public void clickAnalizar() {
        waitUtils.waitForClickable(btnAnalizar).click();
    }

    /** Escribe un síntoma y hace clic en Analizar. */
    public void diagnosticar(String sintoma) {
        escribirSintoma(sintoma);
        clickAnalizar();
    }

    /** Verifica que el botón Analizar esté visible y habilitado. */
    public boolean isBotonAnalizarVisible() {
        try {
            return waitUtils.waitForVisible(btnAnalizar).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isBotonAnalizarEnabled() {
        try {
            return driver.findElement(btnAnalizar).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    /** Verifica si el botón de limpiar aparece cuando hay texto. */
    public boolean isBtnClearVisible() {
        try {
            WebElement clear = driver.findElement(btnClearInput);
            return clear.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Verifica si el filtro lateral está presente. */
    public boolean isFiltroDisponible() {
        try {
            return driver.findElement(filterBtn).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getNumeroResultados() {
        List<WebElement> items = driver.findElements(resultadosItems);
        return items.size();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTituloPagina() {
        try {
            return waitUtils.waitForVisible(tituloPagina).getText();
        } catch (Exception e) {
            return driver.getTitle();
        }
    }
}
