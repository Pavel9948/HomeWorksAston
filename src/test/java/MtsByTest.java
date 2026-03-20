import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsByTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String BASE_URL = "https://www.mts.by/";
    private static final String MORE_INFO_URL =
            "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get(BASE_URL);
        acceptCookiesIfPresent();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void checkBlockTitle() {
        WebElement block = getOnlineTopUpBlock();
        String text = block.getText().replace("\n", " ").replaceAll("\\s+", " ").trim();

        assertTrue(text.contains("Онлайн пополнение"));
        assertTrue(text.contains("без комиссии"));
    }

    @Test
    void checkPaymentSystemLogos() {
        WebElement block = getOnlineTopUpBlock();

        assertTrue(isLogoPresent(block, "visa"),
                "Не найден логотип Visa");

        assertTrue(isLogoPresent(block, "verified", "visa"),
                "Не найден логотип Verified by Visa");

        assertTrue(isLogoPresent(block, "mastercard"),
                "Не найден логотип MasterCard");

        assertTrue(isLogoPresent(block, "mastercard", "secure"),
                "Не найден логотип MasterCard SecureCode");

        assertTrue(isLogoPresent(block, "belkart"),
                "Не найден логотип Белкарт");
    }

    private boolean isLogoPresent(WebElement block, String... keywords) {
        return block.findElements(By.xpath(".//img"))
                .stream()
                .filter(WebElement::isDisplayed)
                .anyMatch(img -> {
                    String src = img.getAttribute("src");
                    String alt = img.getAttribute("alt");
                    String title = img.getAttribute("title");

                    String fullText = ((src == null ? "" : src) + " "
                            + (alt == null ? "" : alt) + " "
                            + (title == null ? "" : title)).toLowerCase();

                    for (String keyword : keywords) {
                        if (!fullText.contains(keyword.toLowerCase())) {
                            return false;
                        }
                    }
                    return true;
                });
    }


    @Test
    void checkMoreInfoLink() {
        WebElement block = getOnlineTopUpBlock();
        WebElement link = block.findElement(By.xpath(".//a[contains(normalize-space(.), 'Подробнее о сервисе')]"));

        String oldWindow = driver.getWindowHandle();
        Set<String> oldWindows = driver.getWindowHandles();

        jsClick(link);

        wait.until(driver -> driver.getWindowHandles().size() > oldWindows.size()
                || driver.getCurrentUrl().contains("poryadok-oplaty"));

        if (driver.getWindowHandles().size() > oldWindows.size()) {
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(oldWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
        }

        wait.until(ExpectedConditions.urlContains("poryadok-oplaty"));
        assertEquals(MORE_INFO_URL, driver.getCurrentUrl());
    }

    @Test
    void fillFieldsAndCheckContinueButton() {
        WebElement block = getOnlineTopUpBlock();

        WebElement servicesTab = block.findElement(By.xpath(".//*[contains(normalize-space(.), 'Услуги связи')]"));
        jsClick(servicesTab);

        List<WebElement> inputs = block.findElements(By.xpath(".//input[not(@type='hidden')]"))
                .stream()
                .filter(WebElement::isDisplayed)
                .collect(Collectors.toList());

        assertTrue(inputs.size() >= 2, "Не найдены видимые поля номера и суммы");

        WebElement phoneInput = inputs.get(0);
        WebElement amountInput = inputs.get(1);

        clearAndType(phoneInput, "297777777");
        clearAndType(amountInput, "10");

        WebElement continueButton = block.findElements(By.xpath(
                        ".//button[contains(normalize-space(.), 'Продолжить')] | " +
                                ".//a[contains(normalize-space(.), 'Продолжить')]"))
                .stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Кнопка 'Продолжить' не найдена"));

        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        assertTrue(continueButton.isEnabled(), "Кнопка 'Продолжить' не активна");

        String currentUrl = driver.getCurrentUrl();
        int windowsBefore = driver.getWindowHandles().size();
        int iframesBefore = driver.findElements(By.tagName("iframe")).size();

        jsClick(continueButton);

        Boolean opened = wait.until(anyOf(
                d -> d.getWindowHandles().size() > windowsBefore,
                d -> d.findElements(By.tagName("iframe")).size() > iframesBefore,
                d -> !d.getCurrentUrl().equals(currentUrl)
        ));

        assertTrue(opened, "После клика по 'Продолжить' не открылся следующий шаг оплаты");
    }

    private WebElement getOnlineTopUpBlock() {
        By locator = By.xpath(
                "(//*[self::section or self::div]" +
                        "[.//*[contains(normalize-space(.), 'Онлайн пополнение')]" +
                        " and .//*[contains(normalize-space(.), 'без комиссии')]])[1]"
        );

        WebElement block = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", block);
        return block;
    }

    private void acceptCookiesIfPresent() {
        try {
            List<WebElement> buttons = driver.findElements(
                    By.xpath("//button[contains(normalize-space(.), 'Принять')]"));
            for (WebElement button : buttons) {
                if (button.isDisplayed()) {
                    jsClick(button);
                    break;
                }
            }
        } catch (Exception ignored) {
        }
    }

    private void clearAndType(WebElement element, String value) {
        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(Keys.DELETE);
        element.sendKeys(value);
    }

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    @SafeVarargs
    private final ExpectedCondition<Boolean> anyOf(ExpectedCondition<Boolean>... conditions) {
        return driver -> {
            for (ExpectedCondition<Boolean> condition : conditions) {
                try {
                    Boolean result = condition.apply(driver);
                    if (Boolean.TRUE.equals(result)) {
                        return true;
                    }
                } catch (Exception ignored) {
                }
            }
            return false;
        };
    }
}