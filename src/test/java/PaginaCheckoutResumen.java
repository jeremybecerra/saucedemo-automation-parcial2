import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaCheckoutResumen
{

    WebDriver driver;

    public PaginaCheckoutResumen(WebDriver driver)
    {
        this.driver = driver;
    }

    public String obtenerTituloCheckout()
    {

        WebElement tituloCheckout = driver.findElement(By.className("title"));

        return tituloCheckout.getText();
    }
}