package pagesTest;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.RegisterPage;

import java.util.UUID;

import static org.junit.Assert.assertTrue;
import static utils.WebDriverFactory.create;

@RunWith(Parameterized.class)
public class RegisterPageTest {
    private RegisterPage registerPage;
    private final String name;
    private final String email;
    private final String password;
    private final boolean expectSuccess;

    public RegisterPageTest(String name, String email, String password, boolean expectSuccess) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.expectSuccess = expectSuccess;
    }

    @Parameterized.Parameters(name = "password={2}")
    public static Object[][] dataTest() {
        return new Object[][] {
                {"Irina", uniqueEmail(), "777yyy", true},
                {"Irina", uniqueEmail(), "777yy", false}
        };
    }

    private static String uniqueEmail() {
        return "ispa85_" + UUID.randomUUID().toString().substring(0, 8) + "@yandex.ru";
    }

    @Before
    public void setup() {
        registerPage = new RegisterPage(create());
        registerPage.open();
    }

    @Test
    @DisplayName("Registration of new User")
    public void registration() {
        registerPage.fillRegistrationForm(name, email, password);
        registerPage.clickRegisterButton();

        if (expectSuccess) {
            assertTrue("После успешной регистрации не открылась страница входа",
                    registerPage.isRedirectedToLogin());
        } else {
            assertTrue("Ожидается сообщение о некорректном пароле",
                    registerPage.isPasswordErrorVisible());
        }
    }

    @After
    public void teardown() {
        registerPage.quit();
    }
}
