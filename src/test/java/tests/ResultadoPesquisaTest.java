package tests;

import org.junit.jupiter.api.BeforeEach;
import tests.BaseTest;
import org.junit.jupiter.api.Test;
import tasks.HomeTask;
import validations.ResultadoPesquisaValidation;
import utils.DriverFactory;

    public class ResultadoPesquisaTest extends BaseTest {

        private HomeTask hometask;
        private ResultadoPesquisaValidation resultadoPesquisaValidation;
        String pesquisa = "Tempo";

        @BeforeEach
        void inicializar() {
            var driver = DriverFactory.getDriver();
            hometask = new HomeTask(driver);
            resultadoPesquisaValidation = new ResultadoPesquisaValidation(driver);
        }

        @Test
        void exibirResultadoPesquisa() {
            hometask.acessarHome();
            hometask.homePesquisar(pesquisa);

        }
    }