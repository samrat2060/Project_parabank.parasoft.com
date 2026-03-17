package Utilities;

import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver,String name){

        try {

        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

        String path = "./Utility/"+name+".png";

        FileHandler.copy(src,new File(path));

        return path;

        } catch (Exception e) {

            return e.getMessage();
        }
    }
}
