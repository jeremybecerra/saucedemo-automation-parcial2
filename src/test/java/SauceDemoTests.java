import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SauceDemoTests extends BaseTest
{

    // SL-6 - Cerrar sesión de usuario correctamente
    @Test
    public void verificarCierreSesionCorrecto() throws InterruptedException
    {

        PaginaLogin paginaLogin = new PaginaLogin(driver);
        PaginaProductos paginaProductos = new PaginaProductos(driver);

        paginaLogin.iniciarSesion("standard_user", "secret_sauce");

        paginaProductos.cerrarSesion();

        Assertions.assertTrue(paginaLogin.botonLoginEstaVisible());
    }

    // SL-30 - Regresar a Products utilizando Continue Shopping
    @Test
    public void verificarRegresoAProductosConContinueShopping()
    {
        PaginaLogin paginaLogin = new PaginaLogin(driver);
        PaginaProductos paginaProductos = new PaginaProductos(driver);
        PaginaCarrito paginaCarrito = new PaginaCarrito(driver);

        paginaLogin.iniciarSesion("standard_user","secret_sauce");

        paginaProductos.agregarProductosAlCarrito();

        paginaProductos.abrirCarrito();

        paginaCarrito.continuarComprando();

        Assertions.assertTrue(paginaProductos.tituloProductosEstaVisible());
    }

    // SL-38 - Continuar Checkout ingresando información válida
    @Test
    public void verificarCheckoutConInformacionValida()
    {
        PaginaLogin paginaLogin = new PaginaLogin(driver);
        PaginaProductos paginaProductos = new PaginaProductos(driver);
        PaginaCarrito paginaCarrito = new PaginaCarrito(driver);
        PaginaCheckoutInformacion paginaCheckoutInformacion = new PaginaCheckoutInformacion(driver);
        PaginaCheckoutResumen paginaCheckoutResumen = new PaginaCheckoutResumen(driver);

        paginaLogin.iniciarSesion("standard_user","secret_sauce");

        paginaProductos.agregarProductosAlCarrito();

        paginaProductos.abrirCarrito();

        paginaCarrito.iniciarCheckout();

        paginaCheckoutInformacion.ingresarInformacion("Jeremy","Becerra","12345");

        paginaCheckoutInformacion.continuar();

        Assertions.assertEquals("Checkout: Overview", paginaCheckoutResumen.obtenerTituloCheckout());
    }

    // SL-39 - Cancelar el ingreso de información del Checkout
    @Test
    public void verificarCancelacionCheckout()
    {

        PaginaLogin paginaLogin = new PaginaLogin(driver);
        PaginaProductos paginaProductos = new PaginaProductos(driver);
        PaginaCarrito paginaCarrito = new PaginaCarrito(driver);
        PaginaCheckoutInformacion paginaCheckoutInformacion =
                new PaginaCheckoutInformacion(driver);

        paginaLogin.iniciarSesion("standard_user", "secret_sauce");

        paginaProductos.agregarProductosAlCarrito();

        paginaProductos.abrirCarrito();

        paginaCarrito.iniciarCheckout();

        paginaCheckoutInformacion.cancelar();

        Assertions.assertEquals("Your Cart", paginaCarrito.obtenerTituloCarrito());
    }

    // SL-40 - Validar error cuando First Name está vacío
    @Test
    public void verificarErrorCuandoFaltaNombre()
    {
        PaginaLogin paginaLogin = new PaginaLogin(driver);
        PaginaProductos paginaProductos = new PaginaProductos(driver);
        PaginaCarrito paginaCarrito = new PaginaCarrito(driver);
        PaginaCheckoutInformacion paginaCheckoutInformacion = new PaginaCheckoutInformacion(driver);

        paginaLogin.iniciarSesion("standard_user", "secret_sauce");

        paginaProductos.agregarProductosAlCarrito();

        paginaProductos.abrirCarrito();

        paginaCarrito.iniciarCheckout();

        paginaCheckoutInformacion.ingresarInformacion("","Becerra","12345");

        paginaCheckoutInformacion.continuar();

        Assertions.assertEquals("Error: First Name is required",paginaCheckoutInformacion.obtenerMensajeError());

    }
}