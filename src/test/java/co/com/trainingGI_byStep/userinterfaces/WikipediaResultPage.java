package co.com.trainingGI_byStep.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class WikipediaResultPage {
    public static final Target PAGE_HEADING = Target.the("page heading").located(By.id("firstHeading"));
}