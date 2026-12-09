
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Alert;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class ejercicio_1 {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(30)
        );

        Path carpeta = Path.of("evidencias_consulta");
        Files.createDirectories(carpeta);

        driver.manage().window().maximize();

        // Abrir DemoBlaze
        driver.get("https://www.demoblaze.com/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("tbodyid")
        ));

        // Primera captura: catalogo
        File captura1 = driver.findElement(By.tagName("body"))
                .getScreenshotAs(OutputType.FILE);

        Files.copy(captura1.toPath(),
                carpeta.resolve("01_catalogo.png"),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Catalogo guardado.");

        // Seleccionar categoria Phones
        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Phones")
        )).click();

        // Seleccionar un telefono
        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Nokia lumia 1520")
        )).click();

        // Esperar el detalle
        wait.until(ExpectedConditions.textToBe(
                By.className("name"), "Nokia lumia 1520"
        ));

        // Segunda captura: detalle
        File captura2 = driver.findElement(By.tagName("body"))
                .getScreenshotAs(OutputType.FILE);

        Files.copy(captura2.toPath(),
                carpeta.resolve("02_detalle.png"),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Detalle guardado.");

        // Agregar al carrito
        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Add to cart")
        )).click();

        // Esperar y aceptar la alerta
        wait.until(ExpectedConditions.alertIsPresent());

        Alert alerta = driver.switchTo().alert();

        System.out.println("Alerta: " + alerta.getText());

        alerta.accept();

        // Abrir carrito
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("cartur")
        )).click();

        // Esperar el producto en el carrito
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[contains(text(),'Nokia lumia 1520')]")
        ));

        // Tercera captura: carrito
        File captura3 = driver.findElement(By.tagName("body"))
                .getScreenshotAs(OutputType.FILE);

        Files.copy(captura3.toPath(),
                carpeta.resolve("03_carrito.png"),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Carrito guardado.");

        System.out.println("Las tres capturas fueron generadas correctamente.");

        driver.quit();
    }
}
