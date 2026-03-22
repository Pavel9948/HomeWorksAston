import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsByTest extends BaseTest {

    @Test
    void checkBlockTitle() {
        String text = homePage.getBlockText();

        assertTrue(text.contains("Онлайн пополнение"));
        assertTrue(text.contains("без комиссии"));
    }

    @Test
    void checkPaymentSystemLogos() {
        assertTrue(homePage.isPaymentLogoPresent("visa"),
                "Не найден логотип Visa");

        assertTrue(homePage.isPaymentLogoPresent("verified", "visa"),
                "Не найден логотип Verified by Visa");

        assertTrue(homePage.isPaymentLogoPresent("mastercard"),
                "Не найден логотип MasterCard");

        assertTrue(homePage.isPaymentLogoPresent("mastercard", "secure"),
                "Не найден логотип MasterCard SecureCode");

        assertTrue(homePage.isPaymentLogoPresent("belkart"),
                "Не найден логотип Белкарт");
    }

    @Test
    void checkMoreInfoLink() {
        String oldWindow = driver.getWindowHandle();
        Set<String> oldHandles = driver.getWindowHandles();

        homePage.openMoreInfo();
        homePage.switchToNewWindowIfOpened(oldHandles, oldWindow);

        assertEquals(TestData.MORE_INFO_URL, driver.getCurrentUrl());
    }

    @Test
    void checkFieldLabelsForEachPaymentType() {
        homePage.selectTab("Услуги связи");
        assertTrue(homePage.isFieldPresentInActiveBlock(TestData.COMMUNICATION_FIELD_1.toArray(new String[0])),
                "Не найдено поле для 'Услуги связи' (номер телефона)");
        assertTrue(homePage.isFieldPresentInActiveBlock(TestData.COMMUNICATION_FIELD_2.toArray(new String[0])),
                "Не найдено поле для 'Услуги связи' (сумма)");

        homePage.selectTab("Домашний интернет");
        assertTrue(homePage.isFieldPresentInActiveBlock(TestData.HOME_INTERNET_FIELD_1.toArray(new String[0])),
                "Не найдено поле для 'Домашний интернет' (номер абонента)");
        assertTrue(homePage.isFieldPresentInActiveBlock(TestData.HOME_INTERNET_FIELD_2.toArray(new String[0])),
                "Не найдено поле для 'Домашний интернет' (сумма)");

        homePage.selectTab("Рассрочка");
        assertTrue(homePage.isFieldPresentInActiveBlock(TestData.INSTALLMENT_FIELD_1.toArray(new String[0])),
                "Не найдено поле для 'Рассрочка' (номер счета)");
        assertTrue(homePage.isFieldPresentInActiveBlock(TestData.INSTALLMENT_FIELD_2.toArray(new String[0])),
                "Не найдено поле для 'Рассрочка' (сумма)");

        homePage.selectTab("Задолженность");
        assertTrue(homePage.isFieldPresentInActiveBlock(TestData.DEBT_FIELD_1.toArray(new String[0])),
                "Не найдено поле для 'Задолженность' (номер счета)");
        assertTrue(homePage.isFieldPresentInActiveBlock(TestData.DEBT_FIELD_2.toArray(new String[0])),
                "Не найдено поле для 'Задолженность' (сумма)");
    }

    @Test
    void checkCommunicationPaymentWindow() {
        PaymentPage paymentPage = homePage
                .fillCommunicationFields(TestData.PHONE_NUMBER, TestData.PAYMENT_AMOUNT)
                .clickContinue();

        assertTrue(paymentPage.isAmountDisplayed(TestData.PAYMENT_AMOUNT),
                "Сумма не отображается в окне оплаты");

        assertTrue(paymentPage.isAmountPresentOnButton(TestData.PAYMENT_AMOUNT),
                "Сумма не отображается на кнопке оплаты");

        assertTrue(paymentPage.isPhoneDisplayed(TestData.PHONE_NUMBER),
                "Номер телефона не отображается в окне оплаты");

        assertTrue(paymentPage.isCardFieldPresent(TestData.CARD_NUMBER_FIELD.toArray(new String[0])),
                "Не найдено поле 'Номер карты'");

        assertTrue(paymentPage.isCardFieldPresent(TestData.CARD_DATE_FIELD.toArray(new String[0])),
                "Не найдено поле 'Срок действия'");

        assertTrue(paymentPage.isCardFieldPresent(TestData.CARD_CVC_FIELD.toArray(new String[0])),
                "Не найдено поле 'CVC/CVV'");

        assertTrue(paymentPage.isPaymentSystemLogoPresent("visa"),
                "Не найден логотип Visa в окне оплаты");

        assertTrue(paymentPage.isPaymentSystemLogoPresent("mastercard"),
                "Не найден логотип MasterCard в окне оплаты");

        assertTrue(paymentPage.isPaymentSystemLogoPresent("belkart"),
                "Не найден логотип Белкарт в окне оплаты");
    }
}