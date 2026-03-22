import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class PaymentPage extends BasePage {

    private static final By IFRAME = By.tagName("iframe");

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public PaymentPage switchToPaymentContext() {
        String originalWindow = driver.getWindowHandle();
        Set<String> existingWindows = driver.getWindowHandles();

        wait.until(d -> {
            try {
                d.switchTo().defaultContent();
            } catch (Exception ignored) {
            }

            if (hasPaymentContent(d)) {
                return true;
            }

            if (!d.findElements(IFRAME).isEmpty()) {
                return true;
            }

            return d.getWindowHandles().size() > existingWindows.size();
        });

        driver.switchTo().defaultContent();
        if (hasPaymentContent(driver)) {
            return this;
        }

        if (switchToPaymentIframe()) {
            return this;
        }

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                driver.switchTo().defaultContent();

                if (hasPaymentContent(driver)) {
                    return this;
                }

                if (switchToPaymentIframe()) {
                    return this;
                }
            }
        }

        throw new NoSuchElementException("Не найдено окно/iframe оплаты");
    }

    private boolean switchToPaymentIframe() {
        driver.switchTo().defaultContent();
        List<WebElement> frames = driver.findElements(IFRAME);

        for (WebElement frame : frames) {
            try {
                driver.switchTo().defaultContent();
                driver.switchTo().frame(frame);

                if (hasPaymentContent(driver)) {
                    return true;
                }

                if (searchNestedFrames()) {
                    return true;
                }
            } catch (Exception ignored) {
            }
        }

        driver.switchTo().defaultContent();
        return false;
    }

    private boolean searchNestedFrames() {
        List<WebElement> nestedFrames = driver.findElements(IFRAME);

        for (WebElement nestedFrame : nestedFrames) {
            try {
                driver.switchTo().frame(nestedFrame);

                if (hasPaymentContent(driver)) {
                    return true;
                }

                if (searchNestedFrames()) {
                    return true;
                }

                driver.switchTo().parentFrame();
            } catch (Exception ignored) {
                try {
                    driver.switchTo().parentFrame();
                } catch (Exception ignoredAgain) {
                }
            }
        }

        return false;
    }

    private boolean hasPaymentContent(SearchContext context) {
        String allText = getAllVisibleText(context).toLowerCase(Locale.ROOT);

        return allText.contains("номер карты")
                || allText.contains("срок действия")
                || allText.contains("cvc")
                || allText.contains("cvv")
                || allText.contains("оплатить")
                || allText.contains("visa")
                || allText.contains("mastercard")
                || allText.contains("belkart")
                || isInputWithMarkersPresent(context, "Номер карты", "Срок действия", "CVC", "CVV", "MM/YY");
    }

    public boolean isAmountDisplayed(String amount) {
        String text = getAllVisibleText(driver).replace(",", ".");
        String expected = amount.replace(",", ".");

        if (text.contains(expected)) {
            return true;
        }

        try {
            double value = Double.parseDouble(expected);
            String withTwoDigits = String.format(Locale.US, "%.2f", value);
            return text.contains(withTwoDigits)
                    || text.contains(withTwoDigits.replace(".", ","));
        } catch (Exception ignored) {
            return false;
        }
    }

    public boolean isAmountPresentOnButton(String amount) {
        List<WebElement> buttons = displayed(driver.findElements(
                By.xpath("//*[self::button or self::a]")
        ));

        for (WebElement button : buttons) {
            String text = normalizeText(button.getText()).replace(",", ".");
            String expected = amount.replace(",", ".");
            if (text.contains(expected)) {
                return true;
            }

            try {
                double value = Double.parseDouble(expected);
                String withTwoDigits = String.format(Locale.US, "%.2f", value);
                if (text.contains(withTwoDigits) || text.contains(withTwoDigits.replace(".", ","))) {
                    return true;
                }
            } catch (Exception ignored) {
            }
        }
        return false;
    }

    public boolean isPhoneDisplayed(String phoneNumber) {
        String digitsOnPage = normalizeDigits(getAllVisibleText(driver));
        String phoneDigits = normalizeDigits(phoneNumber);

        return digitsOnPage.contains(phoneDigits)
                || digitsOnPage.contains("375" + phoneDigits);
    }

    public boolean isCardFieldPresent(String... markers) {
        return isInputWithMarkersPresent(driver, markers) || isAnyVisibleTextPresent(driver, markers);
    }

    public boolean isPaymentSystemLogoPresent(String... keywords) {
        return isImagePresent(driver, keywords) || isAnyVisibleTextPresent(driver, keywords);
    }
}