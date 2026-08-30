import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaLogin
{

    WebDriver driver;

    public PaginaLogin(WebDriver driver)
    {
        this.driver = driver;
    }

    public void iniciarSesion(String usuario, String contrasena)
    {

        WebElement campoUsuario = driver.findElement(By.id("user-name"));
        campoUsuario.sendKeys(usuario);

        WebElement campoContrasena = driver.findElement(By.id("password"));
        campoContrasena.sendKeys(contrasena);

        WebElement botonLogin = driver.findElement(By.id("login-button"));
        botonLogin.click();
    }

    public boolean botonLoginEstaVisible()
    {

        WebElement botonLogin = driver.findElement(By.id("login-button"));

        return botonLogin.isDisplayed();
    }
}