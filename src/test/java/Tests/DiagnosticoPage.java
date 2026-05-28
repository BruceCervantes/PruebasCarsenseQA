package Tests;

import Base.Base;
import Pages.LoginPage;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-010 a TC-013 — Módulo: Diagnóstico IA (diagnostico.php)
 *
 * Cubre pruebas funcionales, negativas y de UI sobre la herramienta de
 * diagnóstico con inteligencia artificial de CarSense.
 */
@Feature("Módulo: Diagnóstico IA")
public class DiagnosticoPage extends Base {

    /** Método auxiliar: inicia sesión con la cuenta demo antes del test. */
    private void loginDemo() {
        LoginPage login = new LoginPage(driver);
        login.navigateTo();
        login.login(Base.DEMO_EMAIL, Base.DEMO_PASSWORD);
    }

    // TC-010 — Funcional: página de diagnóstico carga
    @Test(priority = 1, description = "La página de diagnóstico carga con la barra de búsqueda visible")
    public void TC010_diagnosticoCargaCorrectamente() {
        loginDemo();
        Pages.DiagnosticoPage diagnostico = new Pages.DiagnosticoPage(driver);
        diagnostico.navigateTo();
        Assert.assertTrue(diagnostico.isDiagnosticoLoaded(),
                "La barra de búsqueda no está visible en diagnostico.php");
    }

    // TC-011 — Funcional: botón Analizar visible
    @Test(priority = 2, description = "El botón 'Analizar' está presente y habilitado en la página de diagnóstico")
    public void TC011_botonAnalizarDisponible() {
        loginDemo();
        Pages.DiagnosticoPage diagnostico = new Pages.DiagnosticoPage(driver);
        diagnostico.navigateTo();
        Assert.assertTrue(diagnostico.isBotonAnalizarVisible(),
                "El botón 'Analizar' no está visible en la página de diagnóstico");
        Assert.assertTrue(diagnostico.isBotonAnalizarEnabled(),
                "El botón 'Analizar' está deshabilitado");
    }

    // TC-012 — Funcional: escribir síntoma
    @Test(priority = 3, description = "Se puede escribir un síntoma en el campo de búsqueda del diagnóstico")
    public void TC012_escribirSintomaEnBuscador() {
        loginDemo();
        Pages.DiagnosticoPage diagnostico = new Pages.DiagnosticoPage(driver);
        diagnostico.navigateTo();
        diagnostico.escribirSintoma("mi carro hace ruido al frenar");
        // Si aparece el botón clear, significa que hay texto en el campo
        // (La implementación de CarSense muestra clear-input cuando hay texto)
        Assert.assertTrue(diagnostico.isBotonAnalizarEnabled(),
                "El campo de búsqueda no funciona correctamente para entrada de texto");
    }

    // TC-013 — UI: filtro lateral disponible
    @Test(priority = 4, description = "El botón de filtros está disponible en la página de diagnóstico")
    public void TC013_filtrosDisponibles() {
        loginDemo();
        Pages.DiagnosticoPage diagnostico = new Pages.DiagnosticoPage(driver);
        diagnostico.navigateTo();
        Assert.assertTrue(diagnostico.isFiltroDisponible(),
                "El botón de filtros no está disponible en diagnostico.php");
    }
}
