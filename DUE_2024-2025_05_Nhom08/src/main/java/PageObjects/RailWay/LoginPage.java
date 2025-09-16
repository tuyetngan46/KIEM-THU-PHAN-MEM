package PageObjects.RailWay;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Common.Constant.Constant;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    // Locators
    private final By txtUsername = By.xpath("//input[@id='username']");
    private final By txtPassword = By.xpath("//input[@id='password']");
    private final By btnLogin = By.xpath("//input[@type='submit' and @value='login']");
    private final By lblErrorMessage = By.xpath("//p[contains(@class, 'message') and contains(@class, 'error')]");

    // Elements
    private WebElement getTxtUsername() {
        return Constant.WEBDRIVER.findElement(txtUsername);
    }
    private WebElement getTxtPassword() {
        return Constant.WEBDRIVER.findElement(txtPassword);
    }
    private WebElement getBtnLogin() {
        return Constant.WEBDRIVER.findElement(btnLogin);
    }
    private WebElement getLblErrorMessage() {
        return Constant.WEBDRIVER.findElement(lblErrorMessage);
    }

    // Methods
    public void login(String username, String password) {
        WebDriverWait wait = new WebDriverWait(Constant.WEBDRIVER, Duration.ofSeconds(10));
        // Điền thông tin đăng nhập
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOf(getTxtUsername()));
        usernameField.clear();
        usernameField.sendKeys(username);
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOf(getTxtPassword()));
        passwordField.clear();
        passwordField.sendKeys(password);
        // Nhấp vào nút đăng nhập
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(getBtnLogin()));
        loginButton.click();
        // Chờ trang tải hoàn tất
        wait.until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete';"));
    }

    public String getErrorMessage() {
        WebDriverWait wait = new WebDriverWait(Constant.WEBDRIVER, Duration.ofSeconds(10));
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("p.message.error.LoginForm")));
        return errorMsg.getText().trim();
    }

    public void open() {
        Constant.WEBDRIVER.get(Constant.RAILWAY_URL);
        HomePage homePage = new HomePage();
        homePage.gotoLoginPage();
    }

    public ForgotPasswordPage gotoForgotPasswordPage() {
        WebDriverWait wait = new WebDriverWait(Constant.WEBDRIVER, Duration.ofSeconds(10));
        WebElement forgotPasswordLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Forgot Password')]")));
        forgotPasswordLink.click();
        return new ForgotPasswordPage();
    }
}