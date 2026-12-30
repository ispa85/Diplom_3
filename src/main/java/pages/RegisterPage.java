package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final By nameField     = By.xpath("(//input[@type='text'])[1]");
    private static final By emailField    = By.xpath("(//input[@type='text'])[2]");
    private static final By passwordField = By.cssSelector("input[type='password']");
    private static final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private static final By passwordError = By.xpath("//p[text()='Некорректный пароль']");
    private static final By LOGIN_LINK =
            By.xpath("//a[text()='Войти']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Открыть страницу регистрации")
    public void open() {
        driver.get(BASE_URL + "/register");
        waitUntilOpened();
    }

    @Step("Заполнить поле «Имя»")
    public void setName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
    }

    @Step("Заполнить поле «Email»")
    public void setEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
    }

    @Step("Заполнить поле «Пароль»")
    public void setPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
    }

    @Step("Заполнить форму регистрации")
    public void fillRegistrationForm(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
    }

    @Step("Нажать кнопку «Зарегистрироваться»")
    public void clickRegisterButton() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    @Step("Проверить, что показано сообщение о некорректном пароле")
    public boolean isPasswordErrorVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    @Step("Проверить, что произошёл переход на страницу входа")
    public boolean isRedirectedToLogin() {
        wait.until(ExpectedConditions.urlContains("/login"));
        return driver.getCurrentUrl().contains("/login");
    }

    @Step("Ожидание открытия страницы регистрации")
    public void waitUntilOpened() {
        wait.until(ExpectedConditions.urlContains("/register"));
    }

    @Step("Перейти на страницу входа по ссылке «Войти»")
    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_LINK)).click();
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    @Step("Закрыть браузер")
    public void quit() {
        if (driver != null) {
            driver.quit();
        }
    }
}
