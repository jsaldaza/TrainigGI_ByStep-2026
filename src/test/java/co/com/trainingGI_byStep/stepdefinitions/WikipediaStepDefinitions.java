package co.com.trainingGI_byStep.stepdefinitions;

import co.com.trainingGI_byStep.questions.ThePageHeading;
import co.com.trainingGI_byStep.tasks.NavigateToWikipedia;
import co.com.trainingGI_byStep.tasks.SearchFor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.trainingGI_byStep.userinterfaces.WikipediaResultPage.PAGE_HEADING;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class WikipediaStepDefinitions {

    @Given("{actor} opens Wikipedia")
    public void opensWikipedia(Actor actor) {
        actor.wasAbleTo(NavigateToWikipedia.homePage());
    }

    @When("{actor} searches for {string}")
    public void searchesFor(Actor actor, String term) {
        actor.attemptsTo(SearchFor.term(term));
    }

    @Then("{actor} should see a heading containing {string}")
    public void shouldSeeHeadingContaining(Actor actor, String expected) {
        actor.attemptsTo(
                WaitUntil.the(PAGE_HEADING, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(ThePageHeading.text()).contains(expected)
        );
    }
}
