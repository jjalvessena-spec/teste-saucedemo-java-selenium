package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {
    private WebDriver driver;

    private By primeiroProduto = By.id("add-to-cart-sauce-labs-backpack");
    private By segundoProduto = By.id("add-to-cart-sauce-labs-bike-light");
    private By carrinhoBadge = By.className("shopping_cart_badge");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean estaNaPaginaDeProdutos() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    public void adicionarDoisProdutosDistintos() {
        driver.findElement(primeiroProduto).click();
        driver.findElement(segundoProduto).click();
    }

    public String obterQuantidadeDoCarrinho() {
        return driver.findElement(carrinhoBadge).getText();
    }
}
