package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    //локатор кнопки "Принять куки"
    private By cookieButton = By.id("rcc-confirm-button");

    //локаторы кнопок "Заказать" (2 штуки)
    private By topButtonOrder = By.xpath(".//div[@class='Header_Nav__AGCXC']/button[text() = 'Заказать']");
    private By bottomButtonOrder = By.xpath(".//div[@class='Home_FinishButton__1_cWm']/button[text() = 'Заказать']");

    //локаторы вопросов и ответов раздела "Вопросы о важном"
    private By questions = By.className("accordion__button");
    private By answers = By.className("accordion__panel");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //метод кликает по кнопке "Принять куки"
    public void acceptCookies() {
        WebElement cookieElement = driver.findElement(cookieButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", cookieElement);
        wait.until(ExpectedConditions.elementToBeClickable(cookieButton));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", cookieElement);
    }

    // метод ждет загрузки Главной страницы
    public void waitForLoadHomePage() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(questions));
    }

    //метод показывает вопрос в разделе "Вопросы о важном"
    public String showQuestion(int index) {
        List<WebElement> questionList = driver.findElements(questions);
        if(index>=0 && index < questionList.size()) {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(questionList.get(index)));
            return questionList.get(index).getText();
        } else
            return "Вопрос не найден";
    }

    //метод кликает по стрелочке вопроса в разделе "Вопросы о важном"
    public void clickQuestion(int index) {
        wait.until(ExpectedConditions.elementToBeClickable(questions));
        List<WebElement> questionList = driver.findElements(questions);
        if(index>=0 && index < questionList.size()) {
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", questionList.get(index));
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", questionList.get(index));
        }
    }

    //метод показывает ответ в разделе "Вопросы о важном"
    public String showAnswer(int index) {
        List<WebElement> answerList = driver.findElements(answers);
        if(index>=0 && index < answerList.size()) {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(answerList.get(index)));
            return answerList.get(index).getText();
        } else
            return "Ответ не найден";
    }

    //метод нажимает на верхнюю кнопку "Заказать"
    public void clickTopButtonOrder() {
        WebElement topButton = driver.findElement(topButtonOrder);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", topButton);
        wait.until(ExpectedConditions.elementToBeClickable(topButtonOrder));
        topButton.click();
    }

    //метод нажимает на нижнюю кнопку "Заказать"
    public void clickBottomButtonOrder() {
        WebElement bottomButton = driver.findElement(bottomButtonOrder);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", bottomButton);
        wait.until(ExpectedConditions.elementToBeClickable(bottomButtonOrder));
        bottomButton.click();
    }
}
