package pages;

import helpers.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResetPasswordPage {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private final By goToLoginLink = By.xpath("//a[@href='/login']");

    private final WebDriver driver;
    private final ElementActions actions;

    public ResetPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    @Step("Открываем страницу восстановления пароля")
    public ResetPasswordPage openResetPasswordPage() {
        driver.get(BASE_URL + "/forgot-password");
        return this;
    }

    @Step("Нажимаем Войти в аккаунт")
    public ResetPasswordPage loginButtonClick() {
        actions.click(goToLoginLink);
        return this;
    }
}