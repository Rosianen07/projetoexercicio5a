package steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.options.BaseOptions;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

public class CalculadoraPO {

    private AndroidDriver driver;

    private URL getUrl() {
        try {
            return new URL(
                    "https://oauth-roh07.ferreira-bfb77:895bf75e-89c2-463e-bc84-51c662f54195@ondemand.us-west-1.saucelabs.com:443/wd/hub");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Before
    public void setUp() {
        var options = new BaseOptions()
                .amend("platformName", "Android")
                .amend("appium:platformVersion", "9.0")
                .amend("appium:deviceName", "Samsung Galaxy S9 FHD GoogleAPI Emulator")
                .amend("appium:deviceOrientation", "portrait")
                .amend("appium:app", "storage:filename=Calculator_8.6.1 (625857114)_APKPure.apk")
                .amend("appium:appPackage", "com.google.android.calculator")
                .amend("appium:appActivity", "com.android.calculator2.Calculator")
                .amend("appium:automationName", "UiAutomator2")
                .amend("browserName", "")
                .amend("appium:ensureWebviewsHavePages", true)
                .amend("appium:nativeWebScreenshot", true)
                .amend("appium:newCommandTimeout", 3600)
                .amend("appium:connectHardwareKeyboard", true);

        driver = new AndroidDriver(this.getUrl(), options);
    }

    @After
    public void finalizar() throws InterruptedException {
        driver.quit();
        Thread.sleep(10000);
    }

    @Dado("que acesso a Calculadora")
    public void que_acesso_a_calculadora() {

    }

    @E("faco a {string} de {int} e {int}")
    public void faco_a_de_e(String operacao, Integer num1, Integer num2) {
        driver.findElement(AppiumBy.accessibilityId(String.valueOf(num1))).click();

        switch (operacao) {
            case "dividir":
                driver.findElement(AppiumBy.accessibilityId("divide")).click();
                break;

            case "multiplicar":
                driver.findElement(AppiumBy.accessibilityId("multiply")).click();
                break;

            case "subtrair":
                driver.findElement(AppiumBy.accessibilityId("minus")).click();
                break;

            default:
                throw new IllegalArgumentException("Operacao desconhecida: " + operacao);
        }

        driver.findElement(AppiumBy.accessibilityId(String.valueOf(num2))).click();

    }

    @Quando("clico no botao igual")
    public void clico_no_botao_igual() {
        driver.findElement(AppiumBy.accessibilityId("equals")).click();
    }

    @Entao("verifico o {int}")
    public void verifico_o_resultado(Integer resultado) {
        String resultadoCalculado = driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final"))
                .getText();
        assertEquals(String.valueOf(resultado), resultadoCalculado);
    }

}