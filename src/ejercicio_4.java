
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ejercicio_4 {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );

        // Crear carpeta y archivo LOG
        Path carpeta = Path.of("registros");
        Files.createDirectories(carpeta);

        Path archivo = carpeta.resolve("prueba_busqueda.log");

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Registrar fecha de inicio
        Files.writeString(archivo,
                "\nInicio: " + LocalDateTime.now().format(formato) + "\n",
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);

        System.out.println("Registro iniciado.");

        // Abrir pagina
        driver.manage().window().maximize();

        driver.get("https://automationexercise.com/products");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("search_product")
        ));

        Files.writeString(archivo,
                "Pagina de productos abierta.\n",
                StandardOpenOption.APPEND);

        System.out.println("Pagina de productos abierta.");

        // Buscar producto
        WebElement busqueda = driver.findElement(
                By.id("search_product")
        );

        busqueda.sendKeys("jean");

        Files.writeString(archivo,
                "Termino buscado: jean\n",
                StandardOpenOption.APPEND);

        System.out.println("Termino buscado: jean");

        // Presionar Search
        driver.findElement(By.id("submit_search")).click();

        // Esperar encabezado de resultados
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Searched Products')]")
        ));

        Files.writeString(archivo,
                "Resultados de busqueda encontrados.\n",
                StandardOpenOption.APPEND);

        System.out.println("Resultados encontrados.");

        // Registrar fecha de finalizacion
        Files.writeString(archivo,
                "Finalizacion: " + LocalDateTime.now().format(formato) + "\n",
                StandardOpenOption.APPEND);

        System.out.println("Registro finalizado.");

        System.out.println("Archivo LOG: "
                + archivo.toAbsolutePath());

        driver.quit();
    }
}
