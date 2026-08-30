# SauceDemo Automation - Segundo Parcial

Proyecto de automatización de pruebas funcionales para la página SauceDemo.

## Tecnologías utilizadas

- Java
- Selenium WebDriver
- JUnit
- Maven
- WebDriverManager
- Page Object Model (POM)

## Página probada

https://www.saucedemo.com/

Usuario utilizado:

```text
standard_user
```

## Escenarios automatizados

### SL-6 - Cerrar sesión de usuario correctamente

Se inicia sesión, se abre el menú lateral, se selecciona Logout y se valida que el usuario regrese a la pantalla de Login.

### SL-30 - Regresar a Products utilizando Continue Shopping

Se agrega un producto al carrito, se ingresa a Your Cart, se selecciona Continue Shopping y se valida que el usuario regrese a Products.

### SL-38 - Continuar Checkout ingresando información válida

Se agrega un producto al carrito, se inicia el Checkout, se ingresan datos válidos, se selecciona Continue y se valida que el sistema muestre Checkout: Overview.

### SL-39 - Cancelar el ingreso de información del Checkout

Se inicia el Checkout, desde Checkout: Your Information se selecciona Cancel y se valida que el sistema regrese a Your Cart.

### SL-40 - Validar error cuando First Name está vacío

Se inicia el Checkout, se deja First Name vacío, se completan Last Name y Postal Code, se selecciona Continue y se valida el siguiente mensaje:

```text
Error: First Name is required
```

## Estructura del proyecto

```text
src/test/java
├── BaseTest.java
├── PaginaLogin.java
├── PaginaProductos.java
├── PaginaCarrito.java
├── PaginaCheckoutInformacion.java
├── PaginaCheckoutResumen.java
└── SauceDemoTests.java
```

## Ejecución de las pruebas

Los escenarios automatizados se encuentran en:

```text
SauceDemoTests.java
```

Las cinco pruebas pueden ejecutarse individualmente o ejecutando la clase completa.

Resultado esperado:

```text
5 tests passed
5 tests total
```

## Patrón de diseño

Se utiliza Page Object Model (POM) para separar la lógica de interacción con cada página, los selectores, las acciones realizadas con Selenium y los casos de prueba con sus assertions.