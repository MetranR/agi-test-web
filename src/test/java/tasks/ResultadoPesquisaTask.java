package tasks;

import org.openqa.selenium.WebDriver;
import pages.HomePage;

public class ResultadoPesquisaTask {

    private WebDriver driver;

    public ResultadoPesquisaTask(WebDriver driver) {
        this.driver = driver;
    }

    public void acessarHome() {
        driver.get("https://blog.agibank.com.br/");
    }

    public void acionarBotaoPesquisa() {
        driver.findElement(HomePage.BOTAO_PESQUISAR).click();
    }

    public void preencherCampoPesquisa(String pesquisa) {
        driver.findElement(HomePage.BOTAO_PESQUISAR).sendKeys(pesquisa);
    }

    public void submeterPesquisa() {
        driver.findElement(HomePage.CAMPO_PESQUISAR).submit();
    }

    public void homePesquisar(String pesquisa) {
        acionarBotaoPesquisa();
        preencherCampoPesquisa(pesquisa);
        submeterPesquisa();
    }
}