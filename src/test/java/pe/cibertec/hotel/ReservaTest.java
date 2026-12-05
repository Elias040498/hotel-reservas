package pe.cibertec.hotel;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    @DisplayName("Caso 5: Rechazar campos en blanco o vacíos")
    void shouldRejectEmptyRequiredFields() {
        LocalDate fechaFutura = LocalDate.now().plusDays(5);

        // Número de habitación vacío
        Reserva r1 = new Reserva("", "Juan Perez", fechaFutura);
        assertEquals("Debe ingresar los datos requeridos", r1.getMensaje());

        // Nombre nulo
        Reserva r2 = new Reserva("101", null, fechaFutura);
        assertEquals("Debe ingresar los datos requeridos", r2.getMensaje());

        // Fecha nula
        Reserva r3 = new Reserva("101", "Juan Perez", null);
        assertEquals("Debe ingresar los datos requeridos", r3.getMensaje());
    }

}
