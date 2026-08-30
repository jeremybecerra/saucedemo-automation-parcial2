import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaProductos
{

    WebDriver driver;

    public PaginaProductos(WebDriver driver)
    {
        this.driver = driver;
    }

    public void cerrarSesion() throws InterruptedException
    {

        WebElement botonMenu =
                driver.findElement(By.id("react-burger-menu-btn"));
        botonMenu.click();

        Thread.sleep(1000);

        WebElement botonCerrarSesion =
                driver.findElement(By.id("logout_sidebar_link"));
        botonCerrarSesion.click();
    }

    public void agregarProductosAlCarrito()
    {
        WebElement botonAgregarProducto = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));

        botonAgregarProducto.click();
    }

    public void abrirCarrito()
    {
        WebElement botonCarrito = driver.findElement(By.className("shopping_cart_link"));
        botonCarrito.click();
    }

    public boolean tituloProductosEstaVisible()
    {
        WebElement tituloProductos = driver.findElement(By.className("title"));
        return tituloProductos.isDisplayed();
    }
}