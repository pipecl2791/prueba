package com.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Mapa de elementos para la página de ejemplo de JQuery UI Datepicker.
 * Define el iframe de demostración, el campo de entrada de fecha y el patrón
 * de localización para seleccionar un día específico del mes actual en el calendario.
 */
public class DatepickerPage {
    public static final Target IFRAME = Target.the("iframe del calendario")
            .located(By.cssSelector(".demo-frame"));

    public static final Target CAMPO_FECHA = Target.the("campo de selección de fecha")
            .located(By.id("datepicker"));

    public static final Target DIA_EN_CALENDARIO = Target.the("día {0} del mes actual")
            .locatedBy("//table[contains(@class,'ui-datepicker-calendar')]//a[normalize-space()='{0}']");

    public static final Target BOTON_MES_SIGUIENTE = Target.the("botón para ir al mes siguiente")
            .located(By.cssSelector(".ui-datepicker-next"));
}

