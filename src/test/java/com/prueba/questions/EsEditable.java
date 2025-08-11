package com.prueba.questions;

import com.prueba.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import org.openqa.selenium.WebElement;

/**
 * Question: indica si el campo de fecha es editable (no-"readonly").
 */
public class EsEditable implements Question<Boolean> {

    public static EsEditable delCampoFecha() {
        return new EsEditable();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        WebElement input = DatepickerPage.CAMPO_FECHA.resolveFor(actor);
        String readonly = input.getAttribute("readonly");
        return readonly == null || readonly.isEmpty();
    }
}



