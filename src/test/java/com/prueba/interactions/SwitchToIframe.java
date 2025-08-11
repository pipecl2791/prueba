package com.prueba.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.WebElement;

/**
 * Interacción Screenplay para cambiar el contexto del navegador
 * hacia un iframe específico identificado por un {@link Target}.
 */
public class SwitchToIframe implements Interaction {

    private final Target iframeTarget;

    public SwitchToIframe(Target iframeTarget) {
        this.iframeTarget = iframeTarget;
    }

    /**
     * Crea una interacción para cambiar al iframe proporcionado.
     * @param iframeTarget Target que ubica el iframe
     * @return interacción instrumentada
     */
    public static SwitchToIframe byTarget(Target iframeTarget) {
        return Tasks.instrumented(SwitchToIframe.class, iframeTarget);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebElement iframeElement = iframeTarget.resolveFor(actor);
        actor.attemptsTo(Switch.toFrame(iframeElement));
    }
}

