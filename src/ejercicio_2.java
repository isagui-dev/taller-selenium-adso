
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

public class ejercicio_2 {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );

        // Crear carpeta
        Path carpeta = Path.of("capturas_componentes");
        Files.createDirectories(carpeta);

        driver.manage().window().maximize();

        // Abrir pagina de productos
        driver.get("https://automationexercise.com/products");

        // Esperar el listado de productos
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".product-image-wrapper")
        ));

        System.out.println("Pagina de productos abierta.");

        // Capturar tarjeta de producto
        WebElement tarjeta = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".product-image-wrapper")
                )
        );

        File captura1 = tarjeta.getScreenshotAs(OutputType.FILE);

        Files.copy(captura1.toPath(),
                carpeta.resolve("tarjeta_producto.png"),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Tarjeta de producto guardada.");

        // Capturar campo de busqueda
        WebElement busqueda = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("search_product")
                )
        );

        File captura2 = busqueda.getScreenshotAs(OutputType.FILE);

        Files.copy(captura2.toPath(),
                carpeta.resolve("campo_busqueda.png"),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Campo de busqueda guardado.");

        // Verificar archivos
        Path archivo1 = carpeta.resolve("tarjeta_producto.png");
        Path archivo2 = carpeta.resolve("campo_busqueda.png");

        if (Files.exists(archivo1) && Files.exists(archivo2)) {
            System.out.println("Los dos archivos existen correctamente.");
        }

        System.out.println("Ubicacion: " + carpeta.toAbsolutePath());

        driver.quit();
    }
}
