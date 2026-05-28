package Pages;

import Utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object Model — Módulo: Perfil de usuario (perfil.php)
 *
 * Encapsula los elementos de la página de perfil de CarSense:
 * datos del usuario, vehículos y edición de cuenta.
 * Requiere sesión activa (redirige a login si no está autenticado).
 *
 * NOTA: Mantiene el nombre ContactoPage.java por compatibilidad con el
 * classpath Maven, pero representa el módulo de Perfil de CarSense.
 */
public class PerfilPage {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public static final String PERFIL_URL = "http://localhost/Carsense/perfil.php";

    // ---- Localizadores ----
    private final By btnEditarPerfil    = By.id("edit-profile-btn");
    private final By userAvatar         = By.cssSelector(".user-avatar");
    private final By btnAgregarVehiculo = By.id("add-vehicle-btn");
    private final By listaVehiculos     = By.cssSelector(".vehicle-card, .card");
    private final By tituloPerfil       = By.cssSelector("h1");
    private final By nombreUsuario      = By.cssSelector(".user-avatar + div div:first-child");

    public PerfilPage(WebDriver driver) {
        this.driver    = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void navigateTo() {
        driver.get(PERFIL_URL);
    }

    /** Verifica que la página de perfil cargó correctamente. */
    public boolean isPerfilLoaded() {
        try {
            return waitUtils.waitForVisible(userAvatar).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Verifica que la URL actual sea la del perfil (no redirigió a login). */
    public boolean esUrlPerfil() {
        return driver.getCurrentUrl().contains("perfil.php");
    }

    /** Hace clic en el botón de editar perfil. */
    public void clickEditarPerfil() {
        waitUtils.waitForClickable(btnEditarPerfil).click();
    }

    public boolean isBotonEditarVisible() {
        try {
            return waitUtils.waitForVisible(btnEditarPerfil).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Devuelve el número de tarjetas de vehículo visibles. */
    public int getNumeroVehiculos() {
        List<WebElement> items = driver.findElements(listaVehiculos);
        return items.size();
    }

    /** Verifica que se muestre el avatar con las iniciales del usuario. */
    public boolean isAvatarVisible() {
        try {
            return waitUtils.waitForVisible(userAvatar).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTituloPagina() {
        try {
            return waitUtils.waitForVisible(tituloPerfil).getText();
        } catch (Exception e) {
            return driver.getTitle();
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
