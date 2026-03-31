package pageobjects;

//import org.openqa.selenium.*;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;


public class OrderPage {

    private WebDriver driver;


    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }


    // Первая форма

    // Поле Имя
    private final By nameField = By.xpath("//input[@placeholder='* Имя']");
    // Поле Фамилия
    private final By lastNameField = By.xpath("//input[@placeholder='* Фамилия']");
    // Поле Адрес
    private final By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    // Выпадающий список Станция метро
    private final By metroDropdown = By.xpath("//input[@placeholder='* Станция метро']");
    // Опция из выпадающего списка Станция метро
    private final String metroDropdownOption = "//div[text()='%s']";
    // Поле Телефон
    private final By phoneNumberField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Вторая форма

    // Открыть календарь
    private final By calendar = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    // Выпадающий список Срок аренды
    private final By periodDropdown = By.xpath("//div[@class='Dropdown-placeholder' and text()='* Срок аренды']");
    private final String periodDropdownOption = "//div[@class='Dropdown-option' and text()='%s']";

    // Чекбокс Цвет самоката
    private final String colorCheckbox = "//input[@id='%s']";
    // Поле Комментарий для курьера
    private final By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    // Кнопка Вперед
    private final By nextButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");

    // Кнопка Заказать внизу формы
    private final By orderButton = By.xpath("//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    // Кнопка Да для подтверждения заказа
    private final By yesButton = By.xpath("//div[@class='Order_Buttons__1xGrp']/button[text()='Да']");
    // Всплывающее окно об успешном оформлении заказа
    private final By successPopup = By.xpath("//div[@class='Order_Modal__YZ-d3']/div[text()='Заказ оформлен']");

    // Заполнение поля Имя
    public void fillNameField(String input) {
        driver.findElement(nameField).sendKeys(input);
    }

    // // Заполнение поля Фамилия
    public void fillLastNameField(String input) {
        driver.findElement(lastNameField).sendKeys(input);
    }

    // Заполнение поля Адрес
    public void fillAddressField(String input) {
        driver.findElement(addressField).sendKeys(input);
    }

    // Раскрыть список метро
    public void expandMetroDropdown() {
        driver.findElement(metroDropdown).click();
    }
    // Выбрать метро из списка по названию
    public void selectMetroOption(String metroName) {
        By metro = By.xpath(String.format(metroDropdownOption, metroName));
        driver.findElement(metro).click();
    }

    // Раскрыть список метро и выбрать метро из списка по названию
    public void selectMetro(String metroName) {
        expandMetroDropdown();
        selectMetroOption(metroName);
    }

    // Заполнить поле Номер телефона
    public void fillPhoneNumberField(String input) {
        driver.findElement(phoneNumberField).sendKeys(input);
    }

    // Указать дату в поле "Когда привезти календарь"
    public void setCalendarDate(String date) {
        driver.findElement(calendar).sendKeys(date);
        driver.findElement(calendar).sendKeys(Keys.ENTER);
    }

    // Раскрыть список срока аренды
    public void expandPeriodDropdown(){
        driver.findElement(periodDropdown).click();
    }

    // Раскрыть список и выбрать период из выпадающего списка
    public void expandAndSelectPeriod(String option) {
        expandPeriodDropdown();
        By period = By.xpath(String.format(periodDropdownOption, option));
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(period));
        driver.findElement(period).click();
    }

    // Выбрать цвет самоката
    public void setColorCheckbox(String color) {
        By colorName = By.xpath(String.format(colorCheckbox,color));
        driver.findElement(colorName).click();
    }

    // Заполнить поле Комментарий
    public void fillCommentField(String input) {
        driver.findElement(commentField).sendKeys(input);
    }

    // Нажать кнопку Вперед
    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    // Нажать кнопку Заказать под формой заказа
    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    // Нажать кнопку Да для подтверждения заказа
    public void clickYesButton() {
        driver.findElement(yesButton).click();
    }

    // Дождаться появления всплывающего окна с сообщением об успешном оформлении заказа
    public boolean checkSuccessPopup() {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(successPopup)).isDisplayed();
    }

    public void openMainPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }
}
