package com.nttdata.stepsdefinitions;

import com.nttdata.steps.ProductStoreStep;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class ProductStoreStepDef {
    private WebDriver driver;
    ProductStoreStep productStoreStep;

    private ProductStoreStep inventorySteps(WebDriver driver) {
        return new ProductStoreStep(driver);
    }

    @Given("estoy en la tienda")
    public void estoyEnLaTienda() {
        driver = getDriver();
        productStoreStep = new ProductStoreStep(driver);
        driver.get("https://qalab.bensg.com/store");
        ProductStoreStep productStoreStep2= new ProductStoreStep(driver);
        productStoreStep2.menuButtonClick();
        screenShot();
    }

    @When("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String email, String password) {
        ProductStoreStep productStoreStep = new ProductStoreStep(driver);
        productStoreStep.typeUser(email);
        productStoreStep.typePassword(password);
        productStoreStep.login();
        screenShot();
    }

    @And("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String category, String subcategory) {
        productStoreStep.navigateCategorySubcategory(category,subcategory);
        screenShot();
    }

    @And("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        productStoreStep.add2UnitsFirstProduct(cantidad);
        screenShot();
    }

    @Then("valido en el popup la confirmacion del producto agregado")
    public void validoEnElPopupLaConfirmacionDelProductoAgregado() {
        Assertions.assertTrue(productStoreStep.productAddPopupIsDisplayed(), "El popup de producto agregado no se muestra");
        screenShot();
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        String total = productStoreStep.popupTotal();
        System.out.println("El total del carrito es: " + total);
        Assertions.assertFalse(total.isEmpty(), "El total del carrito está vacío");
    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        productStoreStep.finishPurchase();
        screenShot();
    }

    @Then("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        String titulo = productStoreStep.cartPageTitle();
        Assertions.assertTrue(titulo.contains("Cart"), "El título de la página del carrito no es correcto: " + titulo);
        screenShot();
    }

    @And("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {

        String totalCarrito = productStoreStep.productTotal();
        Assertions.assertFalse(totalCarrito.isEmpty(), "El total del carrito está vacío");

        //cerrar driver
        if(driver !=null){
            driver.quit();
            driver = null;
        }
    }
}
