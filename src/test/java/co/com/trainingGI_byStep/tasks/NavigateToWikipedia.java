package co.com.trainingGI_byStep.tasks;

import co.com.trainingGI_byStep.userinterfaces.WikipediaHomePage;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.Actor;

public class NavigateToWikipedia implements Task {

    public static NavigateToWikipedia homePage() {
        return Tasks.instrumented(NavigateToWikipedia.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.browserOn().the(WikipediaHomePage.class));
    }
}
