import com.xyz.core.DriverManager;
import org.openqa.selenium.By;

public class TestDriver {

    static void main() {
        DriverManager driverManager = new DriverManager();
        driverManager.initializeDriver();

        driverManager.getDriver().findElement(By.xpath("//android.widget.TextView[@content-desc=\"CapCut\"]")).click();

        driverManager.quitDriver();
    }
}
