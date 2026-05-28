package Tests;

import Base.Base;
import Pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-001 a TC-005 — Módulo: Login / Autenticación (login.php)
 *
 * Cubre pruebas funcionales, negativas y de UI sobre el formulario
 * de inicio de sesión de CarSense.
 */
@Feature("Módulo: Login / Autenticación")
public class LoginTest extends Base {

    // TC-001 — Funcional: formulario visible
    @Test(priority = 1, description = "El formulario de login carga con campo email y contraseña visibles")
    public void TC001_formularioLoginVisible() {
        LoginPage login = new LoginPage(driver);
        login.navigateTo();
        Assert.assertTrue(login.isLoginFormDisplayed(),
                "El formulario de login no está visible en login.php");
    }

    // TC-002 — Funcional: login exitoso
    @Test(priority = 2, description = "Login exitoso con credenciales demo redirige a index.php")
    public void TC002_loginExitosoRedirigeDashboard() {
        LoginPage login = new LoginPage(driver);
        login.navigateTo();
        login.login(Base.DEMO_EMAIL, Base.DEMO_PASSWORD);
        Assert.assertTrue(
                login.getCurrentUrl().contains("index.php") || login.getCurrentUrl().endsWith("Carsense/"),
                "No redirigió al dashboard tras login exitoso. URL: " + login.getCurrentUrl()
        );
    }

    // TC-003 — Negativa: contraseña incorrecta
    @Test(priority = 3, description = "Login con contraseña incorrecta muestra mensaje de error")
    public void TC003_loginPasswordIncorrecta() {
        LoginPage login = new LoginPage(driver);
        login.navigateTo();
        login.login(Base.DEMO_EMAIL, "contraseñaWrong999");
        Assert.assertTrue(login.hayMensajeError(),
                "No apareció mensaje de error con contraseña incorrecta");
    }

    // TC-004 — Negativa: campos vacíos
    @Test(priority = 4, description = "Login con email y contraseña vacíos no redirige a index.php")
    public void TC004_loginCamposVacios() {
        LoginPage login = new LoginPage(driver);
        login.navigateTo();
        login.login("", "");
        boolean permanecioEnLogin = login.getCurrentUrl().contains("login.php")
                || login.hayMensajeError();
        Assert.assertTrue(permanecioEnLogin,
                "El sistema permitió login con campos vacíos. URL: " + login.getCurrentUrl());
    }

    // TC-005 — UI: enlace de recuperación de contraseña
    @Test(priority = 5, description = "El enlace '¿Olvidaste tu contraseña?' está visible y redirige")
    public void TC005_enlaceOlvideContrasena() {
        LoginPage login = new LoginPage(driver);
        login.navigateTo();
        Assert.assertTrue(login.isEnlaceOlvideVisible(),
                "El enlace '¿Olvidaste tu contraseña?' no está visible en login.php");
        login.clickOlvideContrasena();
        Assert.assertTrue(
                login.getCurrentUrl().contains("olvide-contrasena"),
                "No redirigió a la página de recuperación. URL: " + login.getCurrentUrl()
        );
    }
}
