package com.prueba.tasks;

import com.prueba.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Tarea: intentar escribir manualmente una fecha en el campo de texto del Datepicker.
 */
public class IntentarEscribirFechaManual implements Task {

    private final String fecha;

    public IntentarEscribirFechaManual(String fecha) {
        this.fecha = fecha;
    }

    public static IntentarEscribirFechaManual conValor(String fecha) {
        return Tasks.instrumented(IntentarEscribirFechaManual.class, fecha);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DatepickerPage.CAMPO_FECHA, isVisible()),
                Enter.theValue(fecha).into(DatepickerPage.CAMPO_FECHA).thenHit(Keys.TAB)
        );
    }
}



