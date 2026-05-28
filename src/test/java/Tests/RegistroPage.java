package Tests;

import Base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-006 a TC-009 — Módulo: Registro de usuario (registro.php)
 *
 * Cubre pruebas funcionales y negativas sobre el formulario de
 * creación de cuenta en CarSense.
 */
public class RegistroPage extends Base {

    // TC-006 — Funcional: formulario visible
    @Test(priority = 1, description = "El formulario de registro carga con los campos de nombre, email y contraseña")
    public void TC006_formularioRegistroVisible() {
        Pages.RegistroPage registro = new Pages.RegistroPage(driver);
        registro.navigateTo();
        Assert.assertTrue(registro.isRegistroFormDisplayed(),
                "El formulario de registro no está visible en registro.php");
    }

    // TC-007 — Negativa: email ya registrado
    @Test(priority = 2, description = "Registro con email ya existente muestra mensaje de error")
    public void TC007_registroEmailDuplicado() {
        Pages.RegistroPage registro = new Pages.RegistroPage(driver);
        registro.navigateTo();
        // El email demo ya existe en la base de datos
        registro.registrar("Usuario Test", Base.DEMO_EMAIL, "password123");
        Assert.assertTrue(registro.hayMensajeError(),
                "No se mostró error al intentar registrar un email ya existente");
    }

    // TC-008 — Negativa: contraseña muy corta
    @Test(priority = 3, description = "Registro con contraseña menor a 6 caracteres muestra error de validación")
    public void TC008_registroPasswordCorta() {
        Pages.RegistroPage registro = new Pages.RegistroPage(driver);
        registro.navigateTo();
        registro.registrar("Usuario Nuevo", "nuevo_" + System.currentTimeMillis() + "@test.com", "abc");
        Assert.assertTrue(registro.hayMensajeError(),
                "El sistema permitió registro con contraseña de menos de 6 caracteres");
    }

    // TC-009 — Negativa: campos obligatorios vacíos
    @Test(priority = 4, description = "Registro con campos vacíos muestra error y permanece en registro.php")
    public void TC009_registroCamposVacios() {
        Pages.RegistroPage registro = new Pages.RegistroPage(driver);
        registro.navigateTo();
        registro.registrar("", "", "");
        boolean permanecioOError = registro.getCurrentUrl().contains("registro.php")
                || registro.hayMensajeError();
        Assert.assertTrue(permanecioOError,
                "El sistema procesó el registro con campos vacíos sin mostrar error");
    }
}
