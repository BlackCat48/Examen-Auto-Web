package com.nttdata.steps;

import com.nttdata.page.ProductPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductStoreStep {
    private WebDriver driver;

    public ProductStoreStep(WebDriver driver) {
        this.driver = driver;
    }

    public void menuButtonClick() {
        driver.findElement(ProductPage.menuLoginButton).click();
    }

    public void typeUser(String email){
        WebElement userInputElement = driver.findElement(ProductPage.userInput);
        userInputElement.sendKeys(email);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPage.loginButton));

    }

    public void typePassword(String password){
        this.driver.findElement(ProductPage.passInput).sendKeys(password);
    }

    public void login(){
        this.driver.findElement(ProductPage.loginButton).click();
    }

    public void navigateCategorySubcategory(String category, String subcategory) {
        try {
            driver.findElement(ProductPage.categoryProduct).click();
            driver.findElement(ProductPage.subcategoryProduct).click();
        } catch (Exception e) {
            throw new RuntimeException("La categoría o subcategoría no existe." + category + "/" + subcategory);
        }
    }

    public void add2UnitsFirstProduct(int cantidad) {
        driver.findElement(ProductPage.firstProductButton).click();
        driver.findElement(ProductPage.firstProductButton).click();
    }

    public boolean productAddPopupIsDisplayed() {
        return driver.findElement(ProductPage.cartPopup).isDisplayed();
    }

    public String popupTotal() {
        return driver.findElement(ProductPage.cartTotal).getText();
    }

    public void finishPurchase() {
        driver.findElement(ProductPage.finishButton).click();
    }

    public String cartPageTitle() {
        return driver.findElement(ProductPage.cartPageTitle).getText();
    }

    public String productTotal() {
        return driver.findElement(ProductPage.cartProductTotal).getText();
    }
}
