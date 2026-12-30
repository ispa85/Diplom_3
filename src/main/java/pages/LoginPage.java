package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final By EMAIL_FIELD = By.xpath("//input[@name='name' and @type='text']");
    private static final By PASSWORD_FIELD = By.xpath("//input[@name='Пароль' and @type='password']");

    private static final By LOGIN_BUTTON   = By.xpath("//button[text()='Войти']");
    private static final By PROFILE_LINK   = By.xpath("//a[contains(@href, '/account')]");
    private static final By COOKIE_ACCEPT = By.className("App_CookieButton__3cvqF");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void setEmail(String email) {
        acceptCookiesIfPresent();
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD)).sendKeys(email);
    }

    public void setPassword(String password) {
        acceptCookiesIfPresent();
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD)).sendKeys(password);
    }

    public void fillLoginForm(String email, String password) {
        acceptCookiesIfPresent();

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD));
        emailField.clear();
        emailField.sendKeys(email);

        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON)).click();
    }

    public boolean isProfileLinkVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(PROFILE_LINK)).isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public void dumpInputs() {
        java.util.List<WebElement> inputs = driver.findElements(By.tagName("input"));
        for (int i = 0; i < inputs.size(); i++) {
            WebElement f = inputs.get(i);
            System.out.println("input[" + i + "] type='" + f.getAttribute("type")
                    + "' | name='" + f.getAttribute("name")
                    + "' | placeholder='" + f.getAttribute("placeholder")
                    + "' | class='" + f.getAttribute("class") + "'");
        }
        System.out.println("URL: " + driver.getCurrentUrl());
    }

    private void acceptCookiesIfPresent() {
        try {
            // ждём кнопку «Принять» до 3 секунд (не блокируем весь тест)
            WebElement cookieBtn = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(COOKIE_ACCEPT));
            cookieBtn.click();
        } catch (org.openqa.selenium.TimeoutException ignored) {
            // баннера нет — ничего не делаем, продолжаем тест
        }
    }
    public void waitUntilOpened() {
        wait.until(driver -> {
            String url = driver.getCurrentUrl();
            return url != null && url.contains("/login");
        });
    }



}

