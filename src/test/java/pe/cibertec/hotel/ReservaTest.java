package pe.cibertec.hotel;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    @DisplayName("Caso 4: Rechazar fecha de reserva pasada o igual a hoy")
    void shouldRejectInvalidReservationDate() {
        LocalDate fechaHoy = LocalDate.now();
        LocalDate fechaAyer = LocalDate.now().minusDays(1);

        Reserva r1 = new Reserva("101", "Juan Perez", fechaHoy);
        assertEquals("Debe ingresar una fecha valida", r1.getMensaje());

        Reserva r2 = new Reserva("101", "Juan Perez", fechaAyer);
        assertEquals("Debe ingresar una fecha valida", r2.getMensaje());
    }

}
