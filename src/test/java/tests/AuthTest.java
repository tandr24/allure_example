package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;

public class AuthTest {
    @Test
    @DisplayName("Авторизация")
    void authGoogle() {
        step("Открываем страницу входа");
        step("Авторизуемся как пользователь", () -> {
            step("Вводим логин");
            step("Вводим пароль");
            step("Нажимаем кнопку Войти");
        });
        step("Проверяем, что авторизовались правильно", () -> {
            step("Видим имя пользователя");
        });
        step("Проверяем, что авторизовались правильно", () -> {
            step("Видим имя пользователя");
        });
    }
}