package com.prueba.questions;

import com.prueba.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Value;

/**
 * Question que obtiene el valor visible en el campo de entrada de fecha del Datepicker.
 */
public class ValorDelCampoFecha implements Question<String> {

    /**
     * Fábrica para crear la pregunta.
     * @return instancia de la pregunta
     */
    public static ValorDelCampoFecha visible() {
        return new ValorDelCampoFecha();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Value.of(DatepickerPage.CAMPO_FECHA).answeredBy(actor);
    }
}

