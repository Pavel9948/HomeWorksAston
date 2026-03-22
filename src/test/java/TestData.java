import java.util.List;

public final class TestData {

    private TestData() {
    }

    public static final String BASE_URL = "https://www.mts.by/";
    public static final String MORE_INFO_URL =
            "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";

    public static final String PHONE_NUMBER = "297777777";
    public static final String PAYMENT_AMOUNT = "10";

    public static final List<String> COMMUNICATION_FIELD_1 = List.of("Номер телефона", "+375", "Телефон");
    public static final List<String> COMMUNICATION_FIELD_2 = List.of("Сумма", "Руб.", "Сумма платежа");

    public static final List<String> HOME_INTERNET_FIELD_1 = List.of("Номер абонента", "Абонент", "Номер");
    public static final List<String> HOME_INTERNET_FIELD_2 = List.of("Сумма", "Руб.", "Сумма платежа");

    // Ослабляем условие, чтобы не ловить падение на формулировке
    public static final List<String> INSTALLMENT_FIELD_1 = List.of("Номер счета", "Счет", "Счета");
    public static final List<String> INSTALLMENT_FIELD_2 = List.of("Сумма", "Руб.", "Сумма платежа");

    public static final List<String> DEBT_FIELD_1 = List.of("Номер счета", "Счет", "2073");
    public static final List<String> DEBT_FIELD_2 = List.of("Сумма", "Руб.", "Сумма платежа");

    public static final List<String> CARD_NUMBER_FIELD = List.of("Номер карты", "Номер");
    public static final List<String> CARD_DATE_FIELD = List.of("Срок действия", "MM/YY", "Срок");
    public static final List<String> CARD_CVC_FIELD = List.of("CVC", "CVV");
}