package helpers;

import java.util.UUID;

public class TestDataGenerator {

    public static String uniqueEmail(String prefix) {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        return prefix + "-" + suffix + "@yandex.ru";
    }
}
