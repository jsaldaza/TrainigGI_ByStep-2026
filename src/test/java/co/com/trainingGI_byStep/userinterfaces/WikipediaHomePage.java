package co.com.trainingGI_byStep.userinterfaces;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("/")
public class WikipediaHomePage extends PageObject {
    public static final Target SEARCH_INPUT = Target.the("search input").located(By.id("searchInput"));
}
