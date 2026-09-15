package pages;

import helpers.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    private final By loginButton = By.xpath("//button[normalize-space()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//a[@href='/account']");

    private final WebDriver driver;
    private final ElementActions actions;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    @Step("Открываем главную страницу")
    public MainPage openMainPage() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Нажимаем Личный кабинет")
    public MainPage personalAccountButtonClick() {
        actions.click(personalAccountButton);
        return this;
    }

    @Step("Нажимаем Войти в аккаунт")
    public MainPage loginButtonClick() {
        actions.click(loginButton);
        return this;
    }
}