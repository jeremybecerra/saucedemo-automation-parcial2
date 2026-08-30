import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class BaseTest
{

    WebDriver driver;

    @BeforeEach
    public void configurarPrueba()
    {
        WebDriverManager.edgedriver().setup();

        EdgeOptions opciones = new EdgeOptions();

        driver = new EdgeDriver(opciones);

        driver.get("https://www.saucedemo.com/");
    }

    @AfterEach
    public void cerrarNavegador()
    {

        driver.quit();
    }
}