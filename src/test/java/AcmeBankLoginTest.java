import java.net.URL;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AcmeBankLoginTest {

    private WebDriver driver;
    @Test
    void configurarWebDriverYAbrirLogin() {
        // 1 y 2. Configurar e inicializar WebDriver para Chrome
        WebDriver driver = new ChromeDriver();

        try {
            // 3. Maximizar ventana
            driver.manage().window().maximize();

            // 4. Eliminar cookies
            driver.manage().deleteAllCookies();

            // 5. Definir un Implicit Wait de 10 segundos
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // 6. Navegar a login_acmebank.html desde resources
            URL resourceUrl = getClass().getClassLoader().getResource("login_acmebank.html");
            if (resourceUrl == null) {
                throw new IllegalStateException("No se encontró login_acmebank.html en resources");
            }
            driver.get(resourceUrl.toExternalForm());

        } finally {
            // driver.quit();
        }
    }

    @Test
    void escenario1LoginExitoso() {
        // A) Configuración del WebDriver
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.manage().deleteAllCookies();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            URL resourceUrl = getClass().getClassLoader().getResource("login_acmebank.html");
            if (resourceUrl == null) {
                throw new IllegalStateException("No se encontró login_acmebank.html en resources");
            }
            driver.get(resourceUrl.toExternalForm());

            // Escenario 1 – Login exitoso
            WebElement inputUsuario = driver.findElement(By.id("username"));
            WebElement inputContrasena = driver.findElement(By.id("password"));
            WebElement btnLogin = driver.findElement(By.id("loginBtn"));

            inputUsuario.clear();
            inputUsuario.sendKeys("admin");

            inputContrasena.clear();
            inputContrasena.sendKeys("12345");

            btnLogin.click();

            WebElement mensajeElemento = driver.findElement(By.id("mensaje"));
            String mensajeObtenido = mensajeElemento.getText().trim();

            assertEquals("Bienvenido, admin", mensajeObtenido);
        } finally {
            // C) Cerrar la sesión
            /*if (driver != null) {
                driver.quit();
            }*/
        }
    }

    @Test
    void escenario2CredencialesInvalidas() {
        driver.findElement(By.id("username")).sendKeys("usuario_incorrecto");
        driver.findElement(By.id("password")).sendKeys("clave_incorrecta");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText().trim();
        assertEquals("Credenciales inválidas", mensaje);
    }

    @Test
    void escenario3CamposVacios() {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText().trim();
        assertEquals("Todos los campos son obligatorios", mensaje);
    }
}