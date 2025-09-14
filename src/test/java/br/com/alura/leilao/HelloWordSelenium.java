package br.com.alura.leilao;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HelloWordSelenium {

    @Test
    public void helloTest(){
        System.setProperty("webdriver.chrome.driver", "R:\\Documentos\\workspace-back\\Alura\\Drivers\\chrome\\chrome.exe");
        WebDriver browser = new ChromeDriver();
        browser.navigate().to("http://localhost:8080/leiloes");
        browser.quit();
    }
}
