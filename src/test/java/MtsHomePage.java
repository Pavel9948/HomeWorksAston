import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class MtsHomePage extends BasePage {

    public MtsHomePage(WebDriver driver) {
        super(driver);
    }

    public MtsHomePage open() {
        driver.get(TestData.BASE_URL);
        acceptCookiesIfPresent();
        return this;
    }

    public void acceptCookiesIfPresent() {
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

    public WebElement getOnlineTopUpBlock() {
        By locator = By.xpath(
                "(//*[self::section or self::div]" +
                        "[.//*[contains(normalize-space(.), 'Онлайн пополнение')]" +
                        " and .//*[contains(normalize-space(.), 'без комиссии')]])[1]"
        );

        WebElement block = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        scrollIntoView(block);
        return block;
    }

    public String getBlockText() {
        return normalizeText(getOnlineTopUpBlock().getText());
    }

    public boolean isPaymentLogoPresent(String... keywords) {
        return isImagePresent(getOnlineTopUpBlock(), keywords);
    }

    public void openMoreInfo() {
        WebElement block = getOnlineTopUpBlock();
        WebElement link = block.findElement(
                By.xpath(".//a[contains(normalize-space(.), 'Подробнее о сервисе')]")
        );
        jsClick(link);
    }

    public void switchToNewWindowIfOpened(Set<String> oldHandles, String oldWindow) {
        wait.until(driver -> driver.getWindowHandles().size() > oldHandles.size()
                || driver.getCurrentUrl().contains("poryadok-oplaty"));

        if (driver.getWindowHandles().size() > oldHandles.size()) {
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(oldWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
        }
    }

    public void selectTab(String tabName) {
        WebElement block = getOnlineTopUpBlock();
        WebElement tab = block.findElement(By.xpath(".//*[contains(normalize-space(.), '" + tabName + "')]"));
        jsClick(tab);
    }

    public boolean isFieldPresentInActiveBlock(String... markers) {
        WebElement block = getOnlineTopUpBlock();
        return isInputWithMarkersPresent(block, markers) || isAnyVisibleTextPresent(block, markers);
    }

    public MtsHomePage fillCommunicationFields(String phone, String amount) {
        WebElement block = getOnlineTopUpBlock();
        selectTab("Услуги связи");

        List<WebElement> inputs = block.findElements(By.xpath(".//input[not(@type='hidden')]"))
                .stream()
                .filter(WebElement::isDisplayed)
                .collect(Collectors.toList());

        if (inputs.size() < 2) {
            throw new NoSuchElementException("Не найдены видимые поля номера и суммы");
        }

        clearAndType(inputs.get(0), phone);
        clearAndType(inputs.get(1), amount);

        return this;
    }

    public PaymentPage clickContinue() {
        WebElement block = getOnlineTopUpBlock();

        WebElement continueButton = block.findElements(By.xpath(
                        ".//button[contains(normalize-space(.), 'Продолжить')] | " +
                                ".//a[contains(normalize-space(.), 'Продолжить')]"))
                .stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Кнопка 'Продолжить' не найдена"));

        int windowsBefore = driver.getWindowHandles().size();
        int iframesBefore = driver.findElements(By.tagName("iframe")).size();
        String currentUrl = driver.getCurrentUrl();

        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        jsClick(continueButton);

        wait.until(d ->
                d.getWindowHandles().size() > windowsBefore
                        || d.findElements(By.tagName("iframe")).size() > iframesBefore
                        || !d.getCurrentUrl().equals(currentUrl)
        );

        return new PaymentPage(driver).switchToPaymentContext();
    }

    private void clearAndType(WebElement element, String value) {
        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(Keys.DELETE);
        element.sendKeys(value);
    }
}