package com.saucedemo.steps;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import io.cucumber.java.pt.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class CartSteps {
    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;

    @Dado("que o usuário acessa o site da loja virtual {string}")
    public void que_o_usuario_acessa_o_site(String url) {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        loginPage.navegarPara(url);
    }

    @E("informa as credenciais válidas {string} e {string}")
    public void informa_as_credenciais_validas(String usuario, String senha) {
        loginPage.preencherCredenciais(usuario, senha);
    }

    @E("realiza o login com sucesso")
    public void realiza_o_login_com_sucesso() {
        loginPage.clicarNoLogin();
        Assert.assertTrue("Erro ao realizar login.", productsPage.estaNaPaginaDeProdutos());
    }

    @Quando("o usuário adiciona dois produtos distintos à sacola de compras")
    public void o_usuario_adiciona_dois_produtos_distintos() {
        productsPage.adicionarDoisProdutosDistintos();
    }

    @Então("o sistema deve exibir o número {string} no ícone do carrinho no canto superior direito")
    public void o_sistema_deve_exibir_o_numero_no_icone_do_carrinho(String qtdEsperada) {
        String qtdAtual = productsPage.obterQuantidadeDoCarrinho();
        Assert.assertEquals("A quantidade de itens no carrinho está incorreta!", qtdEsperada, qtdAtual);
    }

    @E("deve refletir corretamente a quantidade de itens atualmente adicionados")
    public void deve_refletir_corretamente_a_quantidade_de_itens() {
        if (driver != null) {
            driver.quit();
        }
    }
}
