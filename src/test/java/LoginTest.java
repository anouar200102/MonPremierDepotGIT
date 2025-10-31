import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LoginTest {

    @Test
    public void validLoginTest () {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        String urlObtenu = driver.getCurrentUrl();
        String urlAttendu = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
        Assertions.assertEquals(urlAttendu, urlObtenu, "Les urls sont differents");
        driver.quit();
    }

    @Test
    public void validerEchecLoginTest () throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(150));
        driver.get("https://login.salesforce.com/");
        driver.findElement(By.id("username")).sendKeys("Admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        //Thread.sleep(10000);
        driver.findElement(By.id("Login")).click();
        String messageObtenu = driver.findElement(By.id("error")).getText();
        String messageAttendu = "Erreur : Vérifiez votre nom d'utilisateur et votre mot de passe. Si vous ne parvenez toujours pas à vous connecter, contactez votre administrateur Salesforce.";
        Assertions.assertEquals(messageAttendu, messageObtenu, "Les messages sont differents");
        driver.quit();
    }
}
