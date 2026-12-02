package com.example.demo.system;

import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    properties = {
        "spring.datasource.url=jdbc:h2:mem:sistema",
        "spring.jpa.hibernate.ddl-auto=create-drop"
    }
)
public class TarefaSystemTest {

    @LocalServerPort
    private int porta;

    private WebDriver driver;
    private WebDriverWait wait;

   @BeforeEach
    public void iniciar() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("http://localhost:" + porta);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("titulo")));
    }

    @AfterEach
    public void finalizar() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void cadastrarTarefa(String titulo, boolean prioritaria) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("titulo"))).sendKeys(titulo);

    if (prioritaria) {
        driver.findElement(
                By.cssSelector("input[name='prioritaria']")
        ).click();
    }

    clicarEAguardar(By.id("adicionar"));
    }

    private WebElement buscarLinha(String titulo) {
    return wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//tbody/tr[td[1]='" + titulo + "']")
        )
    );
    } 

    private void clicarEAguardar(By localizador) {
    WebElement paginaAnterior =
            driver.findElement(By.tagName("html"));

    wait.until(ExpectedConditions.elementToBeClickable(
            localizador)).click();

    wait.until(ExpectedConditions.stalenessOf(
            paginaAnterior));

    wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("titulo")));
    }

    @Test
    public void deveCadastrarTarefaPelaInterface() {
        String titulo = "Estudar-" + UUID.randomUUID();

        cadastrarTarefa(titulo, false);

        WebElement linha = buscarLinha(titulo);

        assertEquals(titulo,
                linha.findElements(By.tagName("td")).get(0).getText());

        assertEquals("PENDENTE",
                linha.findElements(By.tagName("td")).get(1).getText());
    }

    @Test
    public void deveCadastrarTarefaPrioritariaPelaInterface() {
        String titulo = "Trabalho-" + UUID.randomUUID();

        cadastrarTarefa(titulo, true);

        assertEquals("true",
                buscarLinha(titulo)
                .findElements(By.tagName("td")).get(2).getText());
    }

    @Test
    public void deveCancelarTarefaPelaInterface() {
     String titulo = "Reuniao-" + UUID.randomUUID();

        cadastrarTarefa(titulo, false);

        clicarEAguardar(By.xpath(
        "//tbody/tr[td[1]='" + titulo +
        "']//button[text()='Cancelar']"
        ));

        assertEquals("CANCELADA",
            buscarLinha(titulo)
            .findElements(By.tagName("td")).get(1).getText());
    }

    @Test
    public void deveVisualizarTarefaConcluidaPelaInterface() {
        String titulo = "Atividade-" + UUID.randomUUID();
        String pendente = "Pendente-" + UUID.randomUUID();

        cadastrarTarefa(titulo, false);
        cadastrarTarefa(pendente, false);

        clicarEAguardar(By.xpath(
            "//tbody/tr[td[1]='" + titulo +
            "']//button[text()='Concluir']"
        ));

        clicarEAguardar(By.linkText("Ver tarefas concluídas"));

        assertEquals("CONCLUIDA",
                buscarLinha(titulo)
                .findElements(By.tagName("td")).get(1).getText());

        assertTrue(driver.findElements(By.xpath(
                "//tbody/tr[td[1]='" + pendente + "']"
        )).isEmpty());
    }

@Test
public void devePesquisarTarefaPelaInterface() {
    String titulo = "Java-" + UUID.randomUUID();
    String outra = "Material-" + UUID.randomUUID();

    cadastrarTarefa(titulo, false);
    cadastrarTarefa(outra, false);

    driver.findElement(By.cssSelector(
        "input[placeholder='Título da tarefa']"
    )).sendKeys(titulo);

    clicarEAguardar(By.xpath(
        "//button[text()='Pesquisar']"
    ));

    assertTrue(buscarLinha(titulo).isDisplayed());

    assertTrue(driver.findElements(By.xpath(
        "//tbody/tr[td[1]='" + outra + "']"
    )).isEmpty());
}
}