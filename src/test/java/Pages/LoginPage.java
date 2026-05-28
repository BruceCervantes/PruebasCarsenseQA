package Pages;

import Utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object Model — Módulo: Login (login.php)
 *
 * Encapsula todos los elementos e interacciones de la página
 * de inicio de sesión de CarSense.
 */
public class LoginPage {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public static final String LOGIN_URL = "http://localhost/Carsense/login.php";

    // ---- Localizadores ----
    private final By inputEmail      = By.cssSelector("input[name='email']");
    private final By inputPassword   = By.id("login-password");
    private final By btnSubmit       = By.cssSelector("button[type='submit'].btn-primary");
    private final By btnDemo         = By.id("demo-btn");
    private final By enlaceOlvide    = By.cssSelector("a[href='olvide-contrasena.php']");
    private final By enlaceRegistro  = By.cssSelector("a[href='registro.php']");
    private final By errorBox        = By.cssSelector(".error-box p");
    private final By logoTexto       = By.cssSelector(".logo-text");

    public LoginPage(WebDriver driver) {
        this.driver    = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void navigateTo() {
        driver.get(LOGIN_URL);
    }

    /** Verifica que el campo de email esté visible (formulario cargado). */
    public boolean isLoginFormDisplayed() {
        try {
            return waitUtils.waitForVisible(inputEmail).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Introduce credenciales y hace clic en el botón de inicio de sesión. */
    public void login(String email, String password) {
        WebElement emailEl = waitUtils.waitForVisible(inputEmail);
        emailEl.clear();
        emailEl.sendKeys(email);

        WebElement passEl = waitUtils.waitForVisible(inputPassword);
        passEl.clear();
        passEl.sendKeys(password);

        waitUtils.waitForClickable(btnSubmit).click();
    }

    /** Hace clic en el botón de acceso con cuenta demo. */
    public void clickDemo() {
        waitUtils.waitForClickable(btnDemo).click();
    }

    /** Devuelve el texto del mensaje de error, o cadena vacía si no hay. */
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

    /** Hace clic en el enlace "¿Olvidaste tu contraseña?". */
    public void clickOlvideContrasena() {
        waitUtils.waitForClickable(enlaceOlvide).click();
    }

    /** Hace clic en el enlace de registro. */
    public void clickRegistrarse() {
        waitUtils.waitForClickable(enlaceRegistro).click();
    }

    public boolean isEnlaceOlvideVisible() {
        try {
            return driver.findElement(enlaceOlvide).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLogotipoVisible() {
        try {
            return waitUtils.waitForVisible(logoTexto).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
