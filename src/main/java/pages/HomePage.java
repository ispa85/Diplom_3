package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final By SIGN_IN_BUTTON =
            By.xpath("//button[.//text()[normalize-space()='Войти в аккаунт']]");
    private static final By ACCOUNT_BUTTON =
            By.xpath("//a[contains(@href,'/account')]");
    private static final By COOKIE_ACCEPT =
            By.className("App_CookieButton__3cvqF");

    private static final By TAB_BUNS     = By.xpath("//span[normalize-space()='Булки']/parent::div");
    private static final By TAB_SAUCES   = By.xpath("//span[normalize-space()='Соусы']/parent::div");
    private static final By TAB_FILLINGS = By.xpath("//span[normalize-space()='Начинки']/parent::div");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Куки-баннер

    @Step("Принять cookies, если баннер присутствует")
    public void acceptCookiesIfPresent() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(COOKIE_ACCEPT)).click();
        } catch (org.openqa.selenium.TimeoutException ignored) {
            // баннера нет — ничего не делаем
        }
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(BASE_URL);
        waitUntilOpened();
    }

    @Step("Ожидание открытия главной страницы")
    public void waitUntilOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(SIGN_IN_BUTTON));
    }

    // Навигация

    @Step("Нажать кнопку «Войти в аккаунт»")
    public void clickSignInButton() {
        acceptCookiesIfPresent();

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(SIGN_IN_BUTTON));

        // Сначала пробуем обычный клик
        try {
            btn.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            // Если не получилось (перекрыли шапкой/баннером) — кликаем через JS
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        // Ждём, что URL изменился
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    @Step("Нажать кнопку «Личный кабинет»")
    public void clickAccountButton() {
        acceptCookiesIfPresent();

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(ACCOUNT_BUTTON));

        // Сначала обычный клик, при перехвате — через JS
        try {
            btn.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        // Для неавторизованного пользователя ждём редирект на форму входа
        wait.until(ExpectedConditions.urlContains("/login"));
    }


    // Конструктор

    @Step("Открыть вкладку «Булки»")
    public By tabBuns() { return TAB_BUNS; }

    @Step("Открыть вкладку «Соусы»")
    public By tabSauces() { return TAB_SAUCES; }

    @Step("Открыть вкладку «Начинки»")
    public By tabFillings() { return TAB_FILLINGS; }

    @Step("Кликнуть по вкладке конструктора")
    public void clickTab(By tabLocator) {
        acceptCookiesIfPresent();
        WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(tabLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoViewIfNeeded();", tab);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);
    }

    @Step("Проверить, что вкладка активна")
    public boolean isTabActive(By tabLocator) {
        // ждём, пока класс вкладки обновится, а не читаем его мгновенно
        return wait.until(ExpectedConditions.attributeContains(tabLocator, "class", "tab_type_current"));
    }
}
