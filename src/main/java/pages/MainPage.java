package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {

    //Локаторы
    private final By loginButton = By.xpath("//button[normalize-space()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//a[@href='/account']");

    // Драйвер
    private WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открываем главную страницу")
    public void openMainPage() {
        driver.get("https://stellarburgers.education-services.ru");
    }

    @Step("Нажимаем Личный кабинет")
    public void personalAccountButtonClick() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Нажимаем Войти в аккаунт")
    public void loginButtonClick() {
        driver.findElement(loginButton).click();
    }

}