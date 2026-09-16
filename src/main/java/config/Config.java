package config;

public final class Config {

    private Config() {
    }

    // Базовый URL приложения
    public static final String BASE_URL = "https://stellarburgers.education-services.ru";

    // Пути страниц (для UI)
    public static final String REGISTER_PATH = "/register";
    public static final String LOGIN_PATH = "/login";
    public static final String FORGOT_PASSWORD_PATH = "/forgot-password";

    // Пути API
    public static final String API_REGISTER_PATH = "/api/auth/register";
    public static final String API_USER_PATH = "/api/auth/user";
}