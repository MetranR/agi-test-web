package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public static final By BOTAO_PESQUISAR = By.xpath("//*[@class='slide-search astra-search-icon'][@role='button']");
    public static final By CAMPO_PESQUISAR = By.id("search-field");

}