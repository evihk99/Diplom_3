package helpers;

import models.User;

import java.util.UUID;

public class TestDataGenerator {

    private static final String DEFAULT_USER_NAME = "Клеопатра";
    private static final String DEFAULT_PASSWORD = "123456";
    private static final String DEFAULT_EMAIL_PREFIX = "cleopatra";

    private TestDataGenerator() {
    }

    public static String uniqueEmail(String prefix) {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        return prefix + "-" + suffix + "@yandex.ru";
    }

    public static User uniqueUser() {
        return uniqueUser(DEFAULT_EMAIL_PREFIX);
    }

    public static User uniqueUser(String prefix) {
        return new User(
                DEFAULT_USER_NAME,
                uniqueEmail(prefix),
                DEFAULT_PASSWORD
        );
    }
}