import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import pageObjects.HomePage;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class QuestionsTest {

    private WebDriver driver;

    @BeforeEach
    public void setUpChrome() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

//    @BeforeEach
//    public void setUpFirefox() {
//        WebDriverManager.firefoxdriver().setup();
//        var options = new FirefoxOptions().configureFromEnv();
//        driver = new FirefoxDriver(options);
//        driver.manage().window().maximize();
//        driver.get("https://qa-scooter.praktikum-services.ru/");
//    }

    static List<Arguments> qna() {
        return List.of(
                Arguments.of(0, "Сколько это стоит? И как оплатить?", "Сутки — 400 рублей. Оплата курьеру — наличными или картой."),
                Arguments.of(1, "Хочу сразу несколько самокатов! Так можно?", "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."),
                Arguments.of(2, "Как рассчитывается время аренды?", "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."),
                Arguments.of(3, "Можно ли заказать самокат прямо на сегодня?", "Только начиная с завтрашнего дня. Но скоро станем расторопнее."),
                Arguments.of(4, "Можно ли продлить заказ или вернуть самокат раньше?", "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."),
                Arguments.of(5, "Вы привозите зарядку вместе с самокатом?", "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."),
                Arguments.of(6, "Можно ли отменить заказ?", "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."),
                Arguments.of(7, "Я живу за МКАДом, привезёте?", "Да, обязательно. Всем самокатов! И Москве, и Московской области.")
                );
    }

    @ParameterizedTest
    @MethodSource("qna")
    public void checkClickQuestionshowAnswer(int idx, String expectedQuestion, String expectedAnswer) {
        HomePage objHomePage = new HomePage(driver);
        objHomePage.acceptCookies();
        objHomePage.waitForLoadHomePage();

        objHomePage.clickQuestion(idx);
        String actualQuestion = objHomePage.showQuestion(idx);
        String actualAnswer = objHomePage.showAnswer(idx);
        assertEquals(expectedQuestion, actualQuestion, "Вопросы не совпадают");
        assertEquals(expectedAnswer, actualAnswer, "Ответы не совпадают");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

}
