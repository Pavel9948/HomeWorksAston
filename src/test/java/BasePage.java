import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final JavascriptExecutor js;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.js = (JavascriptExecutor) driver;
    }

    protected void scrollIntoView(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    protected void jsClick(WebElement element) {
        scrollIntoView(element);
        js.executeScript("arguments[0].click();", element);
    }

    protected String normalizeText(String text) {
        if (text == null) {
            return "";
        }
        return text.replace('\u00A0', ' ')
                .replace("\n", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    protected String normalizeDigits(String text) {
        if (text == null) {
            return "";
        }
        return text.replaceAll("\\D", "");
    }

    protected List<WebElement> displayed(List<WebElement> elements) {
        List<WebElement> result = new ArrayList<>();
        for (WebElement element : elements) {
            try {
                if (element.isDisplayed()) {
                    result.add(element);
                }
            } catch (StaleElementReferenceException ignored) {
            }
        }
        return result;
    }

    protected boolean containsIgnoreCase(String actual, String expected) {
        return normalizeText(actual).toLowerCase(Locale.ROOT)
                .contains(normalizeText(expected).toLowerCase(Locale.ROOT));
    }

    protected boolean isAnyVisibleTextPresent(SearchContext context, String... variants) {
        List<WebElement> elements = context.findElements(By.xpath(".//*"));
        for (WebElement element : elements) {
            try {
                if (!element.isDisplayed()) {
                    continue;
                }
                String text = normalizeText(element.getText());
                for (String variant : variants) {
                    if (containsIgnoreCase(text, variant)) {
                        return true;
                    }
                }
            } catch (Exception ignored) {
            }
        }
        return false;
    }

    protected boolean isInputWithMarkersPresent(SearchContext context, String... variants) {
        List<WebElement> inputs = displayed(context.findElements(
                By.xpath(".//input[not(@type='hidden')] | .//textarea")
        ));

        for (WebElement input : inputs) {
            if (matchesInput(input, variants)) {
                return true;
            }
        }
        return false;
    }

    protected boolean matchesInput(WebElement input, String... variants) {
        List<String> attributes = new ArrayList<>();
        attributes.add(input.getAttribute("placeholder"));
        attributes.add(input.getAttribute("aria-label"));
        attributes.add(input.getAttribute("name"));
        attributes.add(input.getAttribute("id"));
        attributes.add(input.getAttribute("title"));
        attributes.add(input.getAttribute("value"));
        attributes.add(input.getAttribute("data-placeholder"));

        for (String attribute : attributes) {
            if (attribute == null) {
                continue;
            }
            for (String variant : variants) {
                if (containsIgnoreCase(attribute, variant)) {
                    return true;
                }
            }
        }

        String id = input.getAttribute("id");
        if (id != null && !id.isBlank()) {
            List<WebElement> labels = driver.findElements(By.xpath("//label[@for='" + id + "']"));
            for (WebElement label : labels) {
                try {
                    if (!label.isDisplayed()) {
                        continue;
                    }
                    String labelText = normalizeText(label.getText());
                    for (String variant : variants) {
                        if (containsIgnoreCase(labelText, variant)) {
                            return true;
                        }
                    }
                } catch (Exception ignored) {
                }
            }
        }

        List<WebElement> ancestors = input.findElements(
                By.xpath("./ancestor::*[self::div or self::label][position() <= 3]")
        );

        for (WebElement ancestor : ancestors) {
            try {
                if (!ancestor.isDisplayed()) {
                    continue;
                }
                String ancestorText = normalizeText(ancestor.getText());
                for (String variant : variants) {
                    if (containsIgnoreCase(ancestorText, variant)) {
                        return true;
                    }
                }
            } catch (Exception ignored) {
            }
        }

        return false;
    }

    protected String getAllVisibleText(SearchContext context) {
        StringBuilder builder = new StringBuilder();
        List<WebElement> elements = context.findElements(By.xpath(".//*"));
        for (WebElement element : elements) {
            try {
                if (!element.isDisplayed()) {
                    continue;
                }
                String text = normalizeText(element.getText());
                if (!text.isBlank()) {
                    builder.append(text).append(" ");
                }
            } catch (Exception ignored) {
            }
        }
        return normalizeText(builder.toString());
    }

    protected boolean isImagePresent(SearchContext context, String... keywords) {
        List<WebElement> images = displayed(context.findElements(By.xpath(".//img")));
        for (WebElement image : images) {
            String combined = (
                    normalizeText(image.getAttribute("src")) + " " +
                            normalizeText(image.getAttribute("alt")) + " " +
                            normalizeText(image.getAttribute("title")) + " " +
                            normalizeText(image.getAttribute("class"))
            ).toLowerCase(Locale.ROOT);

            boolean allMatched = true;
            for (String keyword : keywords) {
                if (!combined.contains(keyword.toLowerCase(Locale.ROOT))) {
                    allMatched = false;
                    break;
                }
            }
            if (allMatched) {
                return true;
            }
        }
        return false;
    }
}