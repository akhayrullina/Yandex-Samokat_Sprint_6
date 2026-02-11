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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.HomePage;
import pageObjects.OrderPage;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderScooterTest {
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

    static List<Arguments> orderDetails() {
        return List.of(
                Arguments.of("top", "Маруся", "Шапочкина", "г. Москва, ул. Полевая, д.17", "Трубная", "89172345678", "15.07.2026", "сутки", "чёрный жемчуг", "без комментариев"),
                Arguments.of("bottom", "Вася", "Кепкин", "г. Волгоград, ул. Ленина, д.9", "Арбатская", "89456785678", "20.10.2026", "двое суток", "серая безысходность", "без комментариев")
        );
    }

    @ParameterizedTest
    @MethodSource("orderDetails")
    public void positiveOrder (String bottom, String name, String lastName, String address, String metro, String telephone, String date, String rentalPeriod, String color, String comment) {
        HomePage objHomePage = new HomePage(driver);
        objHomePage.acceptCookies();
        objHomePage.waitForLoadHomePage();
        //Клик по верхней или нижней кнопке "Заказать"
        if (bottom.equals("top")) {
            objHomePage.clickTopButtonOrder();
        } else {
            objHomePage.clickBottomButtonOrder();
        }

        OrderPage objOrderPage = new OrderPage(driver);
        objOrderPage.waitForLoadOrderPage();

        //Заполнение всех полей
        objOrderPage.setName(name);
        objOrderPage.setLastName(lastName);
        objOrderPage.setAddress(address);
        objOrderPage.setMetro(metro);
        objOrderPage.setTelephone(telephone);
        objOrderPage.clickButtonNext();
        objOrderPage.setDeliveryDate(date);
        objOrderPage.setCheckboxColor(color);
        objOrderPage.setComment(comment);
        objOrderPage.setRentalPeriod(rentalPeriod);
        objOrderPage.clickButtonOrder();
        objOrderPage.clickButtonYes();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(objOrderPage.windowOrderPlaced()));

        assertTrue(driver.findElement(objOrderPage.windowOrderPlaced()).isDisplayed());
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
