import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaCarrito {

    WebDriver driver;

    public PaginaCarrito(WebDriver driver)
    {
        this.driver = driver;
    }

    public void continuarComprando()
    {

        WebElement botonContinuarComprando =
                driver.findElement(By.id("continue-shopping"));

        botonContinuarComprando.click();
    }

    public void iniciarCheckout()
    {
        WebElement botonCheckout = driver.findElement(By.id("checkout"));
        botonCheckout.click();
    }

    public String obtenerTituloCarrito()
    {
        WebElement tituloCarrito = driver.findElement(By.className("title"));
        return tituloCarrito.getText();
    }
}