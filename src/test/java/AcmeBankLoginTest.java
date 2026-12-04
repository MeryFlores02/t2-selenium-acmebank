import java.net.URL;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class AcmeBankLoginTest {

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
}