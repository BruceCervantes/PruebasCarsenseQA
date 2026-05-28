package Base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Clase base para todas las pruebas de CarSense.
 * Inicializa y cierra el WebDriver antes y después de cada prueba.
 * Aplica buenas prácticas: WebDriverWait en lugar de Thread.sleep,
 * configuración centralizada y limpieza garantizada en tearDown.
 */
public class Base {

    protected WebDriver driver;
    protected WebDriverWait wait;

    // URL base local donde corre CarSense (XAMPP / WAMP / Laravel Herd)
    public static final String BASE_URL = "http://localhost/Carsense/";

    // Credenciales de la cuenta demo integrada en login.php
    public static final String DEMO_EMAIL    = "Pruebas@QA.com";
    public static final String DEMO_PASSWORD = "PruebasQA";

    private static final int IMPLICIT_WAIT = 10;
    private static final int EXPLICIT_WAIT = 15;

    @BeforeMethod
    public void setUp() {
        // WebDriverManager descarga y configura ChromeDriver automáticamente
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));

        driver.get(BASE_URL);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public String getBaseUrl() {
        return BASE_URL;
    }
}
