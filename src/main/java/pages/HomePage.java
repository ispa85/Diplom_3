package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final By SIGN_IN_BUTTON =
            By.xpath("//button[.//text()[normalize-space()='Войти в аккаунт']]");
    private static final By ACCOUNT_BUTTON =
            By.cssSelector(".AppHeader_header__linkText__3q_va.ml-2");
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

    public void acceptCookiesIfPresent() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(COOKIE_ACCEPT)).click();
        } catch (org.openqa.selenium.TimeoutException ignored) {
            // баннера нет — ничего не делаем
        }
    }

    // Навигация

    public void clickSignInButton() {
        acceptCookiesIfPresent();

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(SIGN_IN_BUTTON));

        // Сначала пробуем обычный клик
        try {
            btn.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            // Если не получилось (перекрыли шапкой/баннером) — бьем через JS
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        // Самое важное: ждём, что URL изменился
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    public void clickAccountButton() {
        acceptCookiesIfPresent();
        wait.until(ExpectedConditions.elementToBeClickable(ACCOUNT_BUTTON)).click();
    }

    // Конструктор

    public By tabBuns()     { return TAB_BUNS; }
    public By tabSauces()   { return TAB_SAUCES; }
    public By tabFillings() { return TAB_FILLINGS; }

    public void clickTab(By tabLocator) {
        acceptCookiesIfPresent();
        WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(tabLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoViewIfNeeded();", tab);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);
    }

    public boolean isTabActive(By tabLocator) {
        // ждём, пока класс вкладки обновится, а не читаем его мгновенно
        return wait.until(ExpectedConditions.attributeContains(tabLocator, "class", "tab_type_current"));
    }

}
