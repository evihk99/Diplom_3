package helpers;

import io.qameta.allure.Step;
import pages.LoginPage;

import static org.junit.Assert.assertNotNull;

public final class UserAssertions {

    private UserAssertions() {
    }

    @Step("Проверяем, что accessToken появился в localStorage")
    public static String assertAccessTokenNotNull(LoginPage loginPage) {
        String accessToken = loginPage.getAccessTokenFromLocalStorage();
        assertNotNull("accessToken не должен быть null после успешного входа", accessToken);
        return accessToken;
    }
}