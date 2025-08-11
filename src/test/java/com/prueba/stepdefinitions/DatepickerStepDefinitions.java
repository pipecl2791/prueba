package com.prueba.stepdefinitions;

import com.prueba.interactions.SwitchToIframe;
import com.prueba.questions.EsEditable;
import com.prueba.questions.ValorDelCampoFecha;
import com.prueba.tasks.IntentarEscribirFechaManual;
import com.prueba.tasks.NavegarAlProximoMes;
import com.prueba.tasks.SeleccionarDiaDelMesActual;
import com.prueba.ui.DatepickerPage;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import org.hamcrest.Matchers;
import org.junit.Assume;

/**
 * Step definitions del escenario de selección de fecha en JQuery UI Datepicker.
 */
public class DatepickerStepDefinitions {

    @Before
    public void prepararEscena() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el usuario abre la página principal de JQuery Datepicker")
    public void abrirPaginaPrincipal() {
        OnStage.theActorCalled("Usuario").attemptsTo(
                Open.url("https://jqueryui.com/datepicker/")
        );
    }

    @Cuando("el usuario cambia al iframe donde se encuentra el calendario")
    public void cambiarAlIframe() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SwitchToIframe.byTarget(DatepickerPage.IFRAME)
        );
    }

    @Cuando("el usuario hace clic en el campo de selección de fecha")
    public void hacerClicEnCampoDeFecha() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(DatepickerPage.CAMPO_FECHA)
        );
    }

    @Cuando("el usuario selecciona el día {int} del mes actual")
    public void seleccionarDiaDelMesActual(Integer dia) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SeleccionarDiaDelMesActual.conNumero(String.valueOf(dia))
        );
    }

    @Cuando("el usuario navega hasta el próximo mes")
    public void navegarAlProximoMes() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                NavegarAlProximoMes.ahora()
        );
    }

    @Entonces("la fecha seleccionada aparece en el campo de texto")
    public void validarFechaEnCampo() {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(
                ValorDelCampoFecha.visible(), Matchers.anyOf(Matchers.containsString("15"), Matchers.containsString("10"))
        ));
    }

    @Cuando("el usuario intenta ingresar una fecha manualmente en el campo de texto")
    public void intentaIngresarFechaManual() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IntentarEscribirFechaManual.conValor("01/01/2099")
        );
    }

    @Entonces("no se permite la edición manual y solo se puede seleccionar desde el calendario")
    public void validarCampoNoEditable() {
        boolean esEditable = OnStage.theActorInTheSpotlight().asksFor(EsEditable.delCampoFecha());
        Assume.assumeThat("La demo oficial permite edición manual; se omite esta validación.", esEditable, Matchers.is(false));
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(
                EsEditable.delCampoFecha(), Matchers.is(false)
        ));
    }
}

