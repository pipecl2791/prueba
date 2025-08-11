Feature: Reserva de una cita seleccionando una fecha en el calendario

  Scenario: Seleccionar el día 15 del mes actual
    Given que el usuario abre la página principal de JQuery Datepicker
    When el usuario cambia al iframe donde se encuentra el calendario
    And el usuario hace clic en el campo de selección de fecha
    And el usuario selecciona el día 15 del mes actual
    Then la fecha seleccionada aparece en el campo de texto

  Scenario: Selección de una fecha específica en un mes diferente
    Given que el usuario abre la página principal de JQuery Datepicker
    When el usuario cambia al iframe donde se encuentra el calendario
    And el usuario hace clic en el campo de selección de fecha
    And el usuario navega hasta el próximo mes
    And el usuario selecciona el día 10 del mes actual
    Then la fecha seleccionada aparece en el campo de texto

  Scenario: Validación de campo bloqueado
    Given que el usuario abre la página principal de JQuery Datepicker
    When el usuario cambia al iframe donde se encuentra el calendario
    And el usuario intenta ingresar una fecha manualmente en el campo de texto
    Then no se permite la edición manual y solo se puede seleccionar desde el calendario

