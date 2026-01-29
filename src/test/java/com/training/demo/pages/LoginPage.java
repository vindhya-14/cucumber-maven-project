package com.training.demo.pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
 
public class LoginPage {
 
    private final WebDriver driver;
 
    private final By username = By.id("username");
 
    private final By password = By.id("password");
 
    private final By loginBtn = By.cssSelector("button[type='submit']");
 
    private final By flashMsg = By.id("flash");
 
    public LoginPage(WebDriver driver) {
 
        this.driver = driver;
 
    }
 
    public void open() {
 
        driver.get("https://the-internet.herokuapp.com/login");
 
    }
 
    public void login(String user, String pass) {
 
        driver.findElement(username).clear();
 
        driver.findElement(username).sendKeys(user);
 
        driver.findElement(password).clear();
 
        driver.findElement(password).sendKeys(pass);
 
        driver.findElement(loginBtn).click();
 
    }
 
    public String getFlashMessage() {
 
        return driver.findElement(flashMsg).getText().trim();
 
    }
 
    public String getCurrentUrl() {
 
        return driver.getCurrentUrl();
 
    }
 
}
 