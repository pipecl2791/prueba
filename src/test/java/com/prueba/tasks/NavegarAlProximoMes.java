package com.prueba.tasks;

import com.prueba.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

/**
 * Tarea para navegar al mes siguiente en el Datepicker.
 */
public class NavegarAlProximoMes implements Task {

    public static NavegarAlProximoMes ahora() {
        return Tasks.instrumented(NavegarAlProximoMes.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DatepickerPage.BOTON_MES_SIGUIENTE, isClickable()),
                Click.on(DatepickerPage.BOTON_MES_SIGUIENTE)
        );
    }
}



