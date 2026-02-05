package co.com.trainingGI_byStep.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

import static co.com.trainingGI_byStep.userinterfaces.WikipediaHomePage.SEARCH_INPUT;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SearchFor implements Task {

    private final String term;

    public SearchFor(String term) {
        this.term = term;
    }

    public static SearchFor term(String term) {
        return Tasks.instrumented(SearchFor.class, term);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(SEARCH_INPUT, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(term).into(SEARCH_INPUT).thenHit(Keys.ENTER)
        );
    }
}
