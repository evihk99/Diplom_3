package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResetPasswordPage {

    private final By goToLoginLink = By.xpath(
            "//p[contains(text(),'Вспомнили пароль')]//a[@href='/login']"
    );

    private WebDriver driver;

    public ResetPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открываем страницу восстановления пароля")
    public void openResetPasswordPage() {
        driver.get("https://stellarburgers.education-services.ru/forgot-password");
    }

    @Step("Нажимаем Войти в аккаунт")
    public void loginButtonClick() {
        driver.findElement(goToLoginLink).click();
    }

}