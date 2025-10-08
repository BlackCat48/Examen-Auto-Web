package com.nttdata.page;

import org.openqa.selenium.By;

public class ProductPage {
    public static By menuLoginButton = By.xpath("//*[@id=\"_desktop_user_info\"]/div/a/span");
    public static By userInput = By.id("field-email");
    public static By passInput = By.id("field-password");
    public static By loginButton = By.xpath("//*[@id=\"submit-login\"]");

    public static By categoryProduct = By.xpath("//*[@id=\"category-3\"]/a");

    public static By subcategoryProduct = By.xpath("//*[@id=\"subcategories\"]/ul/li[1]/div[1]/a/picture/img");
    public static By firstProductButton = By.xpath("//*[@id=\"js-product-list\"]/div[1]/div/article/div/div[1]/a/picture/img");
    public static By cartPopup = By.id("shopping_cart_container");
    public static By cartTotal = By.id("cart_contents_container");
    public static By finishButton = By.xpath("//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[2]/div/div/a");
    public static By cartPageTitle = By.cssSelector("h4");
    public static By cartProductTotal = By.xpath("//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[2]/div/p[4]/span[2]");
}

