package Pages;

import Utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object Model — Módulo: Sistemas del vehículo (sistemas.php)
 *
 * Encapsula los elementos de la página de sistemas de CarSense:
 * buscador de sistemas, listado de tarjetas, imagen del vehículo.
 *
 * NOTA: Mantiene el nombre HomePage.java por compatibilidad con el
 * classpath Maven, pero representa el módulo de Sistemas de CarSense.
 */
public class HomePage {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public static final String SISTEMAS_URL  = "http://localhost/Carsense/sistemas.php";
    public static final String INDEX_URL     = "http://localhost/Carsense/index.php";
    public static final String LOGIN_URL     = "http://localhost/Carsense/login.php";

    // ---- Localizadores ----
    private final By searchSistema   = By.id("sys-search");
    private final By tarjetasSistema = By.cssSelector(".system-card, .sys-card, [class*='system']");
    private final By tituloPagina    = By.cssSelector("h1");
    private final By imagenVehiculo  = By.cssSelector(".theme-img");
    private final By navDiagnostico  = By.cssSelector("a[href='diagnostico.php']");
    private final By navPerfil       = By.cssSelector("a[href='perfil.php']");
    private final By navLogout       = By.cssSelector("a[href='logout.php']");
    private final By systemPills     = By.cssSelector(".system-pill");
    private final By heroTitle       = By.cssSelector(".hero-h1");

    public HomePage(WebDriver driver) {
        this.driver    = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void navigateTo() {
        driver.get(SISTEMAS_URL);
    }

    public void navigateToIndex() {
        driver.get(INDEX_URL);
    }

    /** Verifica que la página de sistemas cargó (buscador visible). */
    public boolean isSistemasLoaded() {
        try {
            return waitUtils.waitForVisible(searchSistema).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Escribe en el buscador de sistemas. */
    public void buscarSistema(String texto) {
        WebElement input = waitUtils.waitForVisible(searchSistema);
        input.clear();
        input.sendKeys(texto);
    }

    public boolean isImagenVehiculoVisible() {
        try {
            return driver.findElement(imagenVehiculo).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getNumeroPillsSistemas() {
        List<WebElement> pills = driver.findElements(systemPills);
        return pills.size();
    }

    public boolean isNavDiagnosticoVisible() {
        try {
            return driver.findElement(navDiagnostico).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLogout() {
        waitUtils.waitForClickable(navLogout).click();
    }

    public boolean isLogoutDisponible() {
        return !driver.findElements(navLogout).isEmpty();
    }

    /** Verifica que la home page carga con el hero principal. */
    public boolean isIndexLoaded() {
        try {
            return waitUtils.waitForVisible(heroTitle).isDisplayed();
        } catch (Exception e) {
            // Si redirigió a login, no está cargada la home
            return false;
        }
    }

    public String getTituloPagina() {
        try {
            return waitUtils.waitForVisible(tituloPagina).getText();
        } catch (Exception e) {
            return driver.getTitle();
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
