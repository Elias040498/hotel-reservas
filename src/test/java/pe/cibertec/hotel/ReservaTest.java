package pe.cibertec.hotel;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    @DisplayName("Caso 2: Rechazar número de habitación inválido")
    void shouldRejectInvalidRoomNumber() {
        LocalDate fechaFutura = LocalDate.now().plusDays(5);

        // Primera letra distinta de 1,2,3
        Reserva r1 = new Reserva("401", "Juan Perez", fechaFutura);
        assertEquals("Ingrese una habitación valida", r1.getMensaje());

        // Menos de 3 caracteres
        Reserva r2 = new Reserva("12", "Juan Perez", fechaFutura);
        assertEquals("Ingrese una habitación valida", r2.getMensaje());

        // Letras en lugar de números
        Reserva r3 = new Reserva("1AB", "Juan Perez", fechaFutura);
        assertEquals("Ingrese una habitación valida", r3.getMensaje());
    }

}
