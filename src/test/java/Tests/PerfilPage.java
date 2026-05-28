package Tests;

import Base.Base;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-014 a TC-016 — Módulo: Perfil de usuario (perfil.php)
 *
 * Cubre pruebas funcionales y de UI sobre la página de perfil de CarSense.
 * Requiere sesión activa; todos los tests hacen login con la cuenta demo.
 */
public class PerfilPage extends Base {

    /** Método auxiliar: inicia sesión con la cuenta demo. */
    private void loginDemo() {
        LoginPage login = new LoginPage(driver);
        login.navigateTo();
        login.login(Base.DEMO_EMAIL, Base.DEMO_PASSWORD);
    }

    // TC-014 — Funcional: perfil carga tras autenticación
    @Test(priority = 1, description = "La página de perfil carga correctamente después de iniciar sesión")
    public void TC014_perfilCargaConSession() {
        loginDemo();
        Pages.PerfilPage perfil = new Pages.PerfilPage(driver);
        perfil.navigateTo();
        Assert.assertTrue(perfil.isPerfilLoaded(),
                "La página de perfil no cargó correctamente o no muestra el avatar del usuario");
    }

    // TC-015 — Funcional: botón editar visible
    @Test(priority = 2, description = "El botón 'Editar' está disponible en la página de perfil")
    public void TC015_botonEditarPerfilVisible() {
        loginDemo();
        Pages.PerfilPage perfil = new Pages.PerfilPage(driver);
        perfil.navigateTo();
        Assert.assertTrue(perfil.isBotonEditarVisible(),
                "El botón 'Editar' no está visible en la página de perfil");
    }

    // TC-016 — Seguridad: redirige a login sin sesión
    @Test(priority = 3, description = "Acceder a perfil.php sin sesión redirige al login")
    public void TC016_perfilSinSesionRedirigaLogin() {
        // Sin hacer login, navegar directo al perfil
        Pages.PerfilPage perfil = new Pages.PerfilPage(driver);
        perfil.navigateTo();
        // Debe redirigir a login.php (auth_check.php en CarSense hace esto)
        Assert.assertTrue(
                perfil.getCurrentUrl().contains("login.php") || !perfil.esUrlPerfil(),
                "El sistema mostró la página de perfil sin sesión activa. URL: " + perfil.getCurrentUrl()
        );
    }
}
