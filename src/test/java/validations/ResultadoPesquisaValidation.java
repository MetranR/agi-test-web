package validations;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.HomePage;

public class ResultadoPesquisaValidation {

    private WebDriver driver;

    public ResultadoPesquisaValidation(WebDriver driver) {
        this.driver = driver;
    }

    public void validarMensagemErro(String mensagemEsperada) {

        String mensagem = driver.findElement(HomePage.BOTAO_PESQUISAR).getText();

        Assertions.assertEquals(mensagemEsperada, mensagem);
    }
}