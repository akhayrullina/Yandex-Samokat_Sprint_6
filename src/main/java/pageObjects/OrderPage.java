package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    //локатор для формы оформления заказа "Для кого самокат"
    private By headerOrderPage = By.className("Order_Content__bmtHS");
    //локатор для поля "Имя"
    private By fieldName = By.xpath(".//div[@class = 'Input_InputContainer__3NykH']/input[@placeholder='* Имя']");
    //локатор для поля "Фамилия"
    private By fieldLastName = By.xpath(".//div[@class = 'Input_InputContainer__3NykH']/input[@placeholder='* Фамилия']");
    //локатор для поля "Адрес"
    private By fieldAddress = By.xpath(".//div[@class = 'Input_InputContainer__3NykH']/input[@placeholder='* Адрес: куда привезти заказ']");
    //локатор для поля "Станция метро"
    private By fieldMetro = By.xpath(".//input[@class='select-search__input']");
    //локатор для поля "Телефон"
    private By fieldTelephone = By.xpath(".//div[@class = 'Input_InputContainer__3NykH']/input[@placeholder='* Телефон: на него позвонит курьер']");
    //локатор для кнопки "Далее"
    private By buttonNext = By.xpath(".//button[text() = 'Далее']");
    //локатор для поля "Календарь
    private By fieldCalendar = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    //локатор для поля "Срок аренды"
    private By fieldRentalPeriod = By.className("Dropdown-placeholder");
    //локаторы для поля "Цвет самоката"
    private By checkboxColorBlack = By.id("black");
    private By checkboxColorGrey = By.id("grey");
    //локатор для поля "Комментарий для курьера"
    private By fieldComment = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    //локатор для кнопки "Заказать"
    private By orderButton = By.xpath(".//div[@class = 'Order_Buttons__1xGrp']/button[text() = 'Заказать']");
    //локаторы для кнопок в окне подтверждения заказа
    private By buttonYes = By.xpath(".//div[@class = 'Order_Buttons__1xGrp']/button[text() = 'Да']");
    private By buttonNo = By.xpath(".//div[@class = 'Order_Buttons__1xGrp']/button[text() = 'Нет']");

    //локатор модального окна "Заказ оформлен"
    private By orderPlaced = By.xpath(".//div[@class = 'Order_ModalHeader__3FDaJ' and text() = 'Заказ оформлен']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //метод ожидает загрузки страницы оформления заказа
    public void waitForLoadOrderPage() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(headerOrderPage));
    }

    //метод заполняет поле "Имя"
    public void setName(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(fieldName));
        driver.findElement(fieldName).sendKeys(name);
    }

    //метод заполняет поле "Фамилия"
    public void setLastName(String lastName) {
        wait.until(ExpectedConditions.elementToBeClickable(fieldLastName));
        driver.findElement(fieldLastName).sendKeys(lastName);
    }

    //метод заполняет поле "Адрес"
    public void setAddress(String address) {
        wait.until(ExpectedConditions.elementToBeClickable(fieldAddress));
        driver.findElement(fieldAddress).sendKeys(address);
    }

    //метод заполняет поле "Станция метро"
    public void setMetro(String metro) {
        wait.until(ExpectedConditions.elementToBeClickable(fieldMetro));
        driver.findElement(fieldMetro).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("select-search__select")));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath(String.format("//div[text()='%s']", metro))));
        driver.findElement(By.xpath(String.format("//div[text()='%s']", metro))).click();
    }

    //метод заполняет поле "Телефон"
    public void setTelephone(String telephone) {
        wait.until(ExpectedConditions.elementToBeClickable(fieldTelephone));
        driver.findElement(fieldTelephone).sendKeys(telephone);
    }

    //метод заполняет поле "Календарь
    public void setDeliveryDate(String date) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(fieldCalendar));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(fieldCalendar));
        wait.until(ExpectedConditions.elementToBeClickable(fieldCalendar));
        driver.findElement(fieldCalendar).sendKeys(date);
    }

    //метод заполняет поле "Срок аренды"
    public void setRentalPeriod(String rentalPeriod) {
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", driver.findElement(fieldRentalPeriod));
        driver.findElement(fieldRentalPeriod).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("Dropdown-menu")));
        driver.findElement(By.xpath(String.format("//div[text()='%s']", rentalPeriod))).click();
    }

    //метод заполняет поле "Цвет самоката"
    public void setCheckboxColor(String color) {
        if (color.equalsIgnoreCase("чёрный жемчуг")) {
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(checkboxColorBlack));
            wait.until(ExpectedConditions.elementToBeClickable(checkboxColorBlack));
            driver.findElement(checkboxColorBlack).click();
        } else if(color.equalsIgnoreCase("серая безысходность")) {
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(checkboxColorGrey));
            wait.until(ExpectedConditions.elementToBeClickable(checkboxColorGrey));
            driver.findElement(checkboxColorGrey).click();
        }
    }

    //метод заполняет поле "Комментарий для курьера"
    public void setComment(String comment) {
        wait.until(ExpectedConditions.elementToBeClickable(fieldComment));
        driver.findElement(fieldComment).sendKeys(comment);
    }

    //метод кликает по кнопке "Далее"
    public void clickButtonNext() {
        WebElement button = driver.findElement(buttonNext);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", button);
        wait.until(ExpectedConditions.elementToBeClickable(buttonNext));
        button.click();
    }

    //метод кликает по кнопке "Заказать"
    public void clickButtonOrder() {
        WebElement button = driver.findElement(orderButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", button);
        wait.until(ExpectedConditions.elementToBeClickable(orderButton));
        button.click();
    }

    //метод нажимает кнопку "Да", чтобы подтвердить заказ
    public void clickButtonYes() {
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(buttonYes));
        wait.until(ExpectedConditions.elementToBeClickable(buttonYes));
        driver.findElement(buttonYes).click();
    }

    public By windowOrderPlaced() {
        return orderPlaced;
    }
}
