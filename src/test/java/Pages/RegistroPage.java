package Pages;

import Utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object Model — Módulo: Registro de usuario (registro.php)
 *
 * Encapsula los elementos del formulario de registro de CarSense,
 * incluyendo datos del usuario y el vehículo opcional.
 *
 * NOTA: Este archivo mantiene el nombre CarritoPage.java por compatibilidad
 * con el classpath del proyecto Maven existente, pero representa
 * la página de Registro de CarSense.
 */
public class RegistroPage {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public static final String REGISTRO_URL = "http://localhost/Carsense/registro.php";

    // ---- Localizadores ----
    private final By inputNombre       = By.cssSelector("input[name='name']");
    private final By inputEmail        = By.cssSelector("input[name='email']");
    private final By inputPassword     = By.cssSelector("input[name='password']");
    private final By btnSubmit         = By.cssSelector("button[type='submit'].btn-primary");
    private final By chkSkipVehicle    = By.cssSelector("input[name='skip_vehicle']");
    private final By enlaceLogin       = By.cssSelector("a[href='login.php']");
    private final By errorBox          = By.cssSelector(".error-box p");
    private final By selectBrand       = By.cssSelector("select[name='vehicle_brand']");
    private final By inputModel        = By.cssSelector("input[name='vehicle_model']");
    private final By inputYear         = By.cssSelector("input[name='vehicle_year']");

    public RegistroPage(WebDriver driver) {
        this.driver    = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void navigateTo() {
        driver.get(REGISTRO_URL);
    }

    /** Verifica que el formulario de registro esté visible. */
    public boolean isRegistroFormDisplayed() {
        try {
            return waitUtils.waitForVisible(inputNombre).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Llena y envía el formulario de registro (sin vehículo). */
    public void registrar(String nombre, String email, String password) {
        WebElement nameEl = waitUtils.waitForVisible(inputNombre);
        nameEl.clear();
        nameEl.sendKeys(nombre);

        WebElement emailEl = waitUtils.waitForVisible(inputEmail);
        emailEl.clear();
        emailEl.sendKeys(email);

        WebElement passEl = waitUtils.waitForVisible(inputPassword);
        passEl.clear();
        passEl.sendKeys(password);

        // Saltar la sección de vehículo si está disponible
        List<WebElement> skips = driver.findElements(chkSkipVehicle);
        if (!skips.isEmpty() && !skips.get(0).isSelected()) {
            skips.get(0).click();
        }

        waitUtils.waitForClickable(btnSubmit).click();
    }

    /** Devuelve el texto del mensaje de error o cadena vacía si no hay. */
    public String getMensajeError() {
        try {
            return waitUtils.waitForVisible(errorBox).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean hayMensajeError() {
        return !driver.findElements(errorBox).isEmpty();
    }

    public void clickIniciarSesion() {
        waitUtils.waitForClickable(enlaceLogin).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
