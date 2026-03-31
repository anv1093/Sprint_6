package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

import static org.junit.jupiter.api.Assertions.*;


public class MainPage {
    private WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Кнопка "да все привыкли" на плашке про куки
    private final By cookieButton = By.className("App_CookieButton__3cvqF");

    // Кнопка "Заказать" вверху страницы
    private final By orderButtonTop = By.className("Button_Button__ra12g");

    // Копка "Заказать" внизу страницы
    private final By orderButtonBottom = By.className("Button_Middle__1CSJM");


    // Вопросы «Вопросы о важном»
    private final String questionXpath = "//div[@id='accordion__heading-%d']";
    // Ответы в разделе «Вопросы о важном»
    private final String answerXpath = "//div[@id='accordion__panel-%d']/p";



    // Закрыть плашку с куки
    public void clickCookieButton() {
        driver.findElement(cookieButton).click();
    }

    // Нажать кнопку Заказать верхнюю или нижнюю (в зависимости о значения boolean в параметрах)
    public void clickOrderButton(boolean isTopButton) {
        if(isTopButton) {
            driver.findElement(orderButtonTop).click();
        }
        else driver.findElement(orderButtonBottom).click();
    }

    // Раскрыть вопрос по индексу
    public void clickQuestion(int index) {
        By questionXpathFull = By.xpath(String.format(questionXpath,index));
        driver.findElement(questionXpathFull).click();
    }
    
    // Получить текст ответа по индексу (индексы вопроса-ответа идентичны)
    public String getQuestionAnswer(int index) {
        By answerXpathFull = By.xpath(String.format(answerXpath,index));
        return driver.findElement(answerXpathFull).getText();
    }

    // Проверить соответствие текста ответа ожидаемому
    public void verifyQuestionAnswer(int index, String expectedAnswer) {
        String actualAnswer = getQuestionAnswer(index);
        assertEquals(expectedAnswer, actualAnswer, "Текст ответа не соответствует ожидаемому");
    }

    // Перейти к блоку «Вопросы о важном»
    public void scrollToQuestions() {
        WebElement element = driver.findElement(By.className("Home_FAQ__3uVm4"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    public void openMainPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }
}
