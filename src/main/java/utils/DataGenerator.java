package utils;

import net.datafaker.Faker;

public class DataGenerator {

    static Faker faker = new Faker();

    public static String generateUsername() {
        return faker.name().username() + System.currentTimeMillis();
    }

    public static String generateEmail() {
        return "test" + System.currentTimeMillis() + "@example.com";
    }

    public static String generatePassword() {
        return "Test1234!";
    }

    public static String generateTitle() {
        return "Title_" + faker.lorem().word() + "_" + System.currentTimeMillis();
    }

    public static String generateContent() {
        return faker.lorem().sentence();
    }
}
