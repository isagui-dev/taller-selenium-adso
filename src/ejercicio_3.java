
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ejercicio_3 {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );

        // Crear carpeta
        Path carpeta = Path.of("evidencias_fecha");
        Files.createDirectories(carpeta);

        // Obtener fecha y hora
        LocalDateTime fecha = LocalDateTime.now();

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

        String fechaHora = fecha.format(formato);

        driver.manage().window().maximize();

        // Abrir DemoBlaze
        driver.get("https://www.demoblaze.com/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("tbodyid")
        ));

        // Primera captura
        File captura1 = driver.findElement(By.tagName("body"))
                .getScreenshotAs(OutputType.FILE);

        Files.copy(captura1.toPath(),
                carpeta.resolve("inicio_" + fechaHora + ".png"),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Captura inicial guardada.");

        // Seleccionar un producto
        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Phones")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Nokia lumia 1520")
        )).click();

        // Esperar el detalle
        wait.until(ExpectedConditions.textToBe(
                By.className("name"), "Nokia lumia 1520"
        ));

        // Segunda captura
        File captura2 = driver.findElement(By.tagName("body"))
                .getScreenshotAs(OutputType.FILE);

        Files.copy(captura2.toPath(),
                carpeta.resolve("detalle_" + fechaHora + ".png"),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Captura del detalle guardada.");

        System.out.println("Fecha y hora: " + fechaHora);
        System.out.println("Archivos guardados en: "
                + carpeta.toAbsolutePath());

        driver.quit();
    }
}
