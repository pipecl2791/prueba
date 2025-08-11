package com.prueba.tasks;

import com.prueba.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

/**
 * Tarea para seleccionar un día específico del mes actual en el calendario del Datepicker.
 */
public class SeleccionarDiaDelMesActual implements Task {

    private final String dia;

    public SeleccionarDiaDelMesActual(String dia) {
        this.dia = dia;
    }

    /**
     * Crea la tarea con el número de día deseado.
     * @param dia número del día (1-31)
     * @return tarea instrumentada
     */
    public static SeleccionarDiaDelMesActual conNumero(String dia) {
        return Tasks.instrumented(SeleccionarDiaDelMesActual.class, dia);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DatepickerPage.DIA_EN_CALENDARIO.of(dia), isClickable()),
                Click.on(DatepickerPage.DIA_EN_CALENDARIO.of(dia))
        );
    }
}

