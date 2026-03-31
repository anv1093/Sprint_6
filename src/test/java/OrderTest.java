import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import pageobjects.MainPage;
import pageobjects.OrderPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class OrderTest {

    @RegisterExtension
    private final DriverExtension extension = new DriverExtension();

    static Stream<Object[]> orderData() {
        return Stream.of(
                new Object[]{
                        true, // верхняя кнопка Заказать
                        "Иван", "Иванов", "ул. Ленина 12124", "Лубянка", "242343432432",
                        "01.12.2026", "сутки", "black", "Комментарий"
                },
                new Object[]{
                        false, // нижняя кнопка Заказать
                        "Илья", "Евгеньев", "ул. Мира, 2", "Кропоткинская", "1234567890123",
                        "05.12.2025", "двое суток", "grey", "21412412412"
                },
                new Object[]{
                        true,
                        "Татьяна", "Смирнова", "пр. Победы д.21, кв.67", "Лубянка", "24234342432",
                        "01.01.2025", "четверо суток", "black", ""
                },
                new Object[]{
                        false,
                        "Имяимя", "Фамилия", "Адрес адрес", "Кропоткинская", "1234567890123",
                        "05.12.2023", "трое суток", "grey", "сммсиисмтмитмитмитмитимтитмт"
                }
        );
    }

    @DisplayName("Позитивный сценарий заказа самоката через верхнюю и нижнюю кнопки заказа")
    @ParameterizedTest
    @MethodSource("orderData")
    void checkQuestionsDropdown(Boolean isTopButton, String name, String lastName, String address, String metro, String phone,
                                String date, String period,  String color, String comment) throws Exception {
        WebDriver driver = extension.getDriver();

        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        mainPage.openMainPage();
        mainPage.clickCookieButton();
        mainPage.clickOrderButton(isTopButton);

        // Заполнение первой формы
        orderPage.fillNameField(name);
        orderPage.fillLastNameField(lastName);
        orderPage.fillAddressField(address);
        orderPage.selectMetro(metro);
        orderPage.fillPhoneNumberField(phone);

        orderPage.clickNextButton();

        // Заполнение второй формы
        orderPage.setCalendarDate(date);
        orderPage.expandAndSelectPeriod(period);
        orderPage.setColorCheckbox(color);
        orderPage.fillCommentField(comment);

        orderPage.clickOrderButton();
        orderPage.clickYesButton();
        orderPage.checkSuccessPopup();
    }
}
