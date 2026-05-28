package Tests;

import Base.Base;
import Pages.HomePage;
import Pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-017 a TC-020 — Módulos: Sistemas del Vehículo y Navegación General
 *
 * Cubre pruebas funcionales y de UI sobre el módulo de sistemas de CarSense
 * y la navegación general de la aplicación.
 */
public class HomePageTest extends Base {

    /** Método auxiliar: inicia sesión con la cuenta demo. */
    private void loginDemo() {
        LoginPage login = new LoginPage(driver);
        login.navigateTo();
        login.login(Base.DEMO_EMAIL, Base.DEMO_PASSWORD);
    }

    // TC-017 — Funcional: página de sistemas carga
    @Test(priority = 1, description = "La página de Sistemas del Vehículo carga con el buscador visible")
    public void TC017_sistemasCargaCorrectamente() {
        loginDemo();
        HomePage sistemas = new HomePage(driver);
        sistemas.navigateTo();
        Assert.assertTrue(sistemas.isSistemasLoaded(),
                "El buscador de sistemas no está visible en sistemas.php");
    }

    // TC-018 — Funcional: imagen del vehículo visible
    @Test(priority = 2, description = "La imagen del vehículo se muestra en la página de Sistemas")
    public void TC018_imagenVehiculoVisible() {
        loginDemo();
        HomePage sistemas = new HomePage(driver);
        sistemas.navigateTo();
        Assert.assertTrue(sistemas.isImagenVehiculoVisible(),
                "La imagen del vehículo no está visible en sistemas.php");
    }

    // TC-019 — UI: pills de sistemas visibles en Home
    @Test(priority = 3, description = "La página de inicio muestra pills de acceso rápido a los sistemas")
    public void TC019_pillsSistemasEnHome() {
        loginDemo();
        HomePage home = new HomePage(driver);
        home.navigateToIndex();
        int pillsCount = home.getNumeroPillsSistemas();
        Assert.assertTrue(pillsCount > 0,
                "No se encontraron pills de sistemas en la página de inicio. Encontrados: " + pillsCount);
    }

    // TC-020 — Funcional: logout redirige a login
    @Test(priority = 4, description = "El enlace de cierre de sesión redirige al login")
    public void TC020_logoutRedirigaLogin() {
        loginDemo();
        HomePage home = new HomePage(driver);
        home.navigateToIndex();
        Assert.assertTrue(home.isLogoutDisponible(),
                "El enlace de logout no está disponible en la barra de navegación");
        home.clickLogout();
        Assert.assertTrue(
                home.getCurrentUrl().contains("login.php") || home.getCurrentUrl().contains("index.php"),
                "El logout no redirigió a login.php. URL actual: " + home.getCurrentUrl()
        );
    }
}
