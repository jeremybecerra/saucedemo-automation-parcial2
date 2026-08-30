import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaCheckoutInformacion
{

    WebDriver driver;

    public PaginaCheckoutInformacion(WebDriver driver)
    {
        this.driver = driver;
    }

    public void ingresarInformacion(
            String nombre,
            String apellido,
            String codigoPostal)
    {

        WebElement campoNombre = driver.findElement(By.id("first-name"));
        campoNombre.sendKeys(nombre);

        WebElement campoApellido = driver.findElement(By.id("last-name"));
        campoApellido.sendKeys(apellido);

        WebElement campoCodigoPostal = driver.findElement(By.id("postal-code"));
        campoCodigoPostal.sendKeys(codigoPostal);
    }

    public void continuar()
    {

        WebElement botonContinuar =
                driver.findElement(By.id("continue"));

        botonContinuar.click();
    }

    public void cancelar()
    {
        WebElement botonCancelar = driver.findElement(By.id("cancel"));
        botonCancelar.click();
    }

    public String obtenerMensajeError()
    {
        WebElement mensajeError = driver.findElement(By.cssSelector("h3[data-test='error']"));
        return mensajeError.getText();
    }
}