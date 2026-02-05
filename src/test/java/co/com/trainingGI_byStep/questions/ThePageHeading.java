package co.com.trainingGI_byStep.questions;

import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Actor;

import static co.com.trainingGI_byStep.userinterfaces.WikipediaResultPage.PAGE_HEADING;

public class ThePageHeading implements Question<String> {

    public static ThePageHeading text() {
        return new ThePageHeading();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(PAGE_HEADING).answeredBy(actor);
    }
}
