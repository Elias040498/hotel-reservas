package pe.cibertec.hotel;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    @DisplayName("Caso 3: Rechazar nombre con menos de 4 caracteres")
    void shouldRejectShortClientName() {
        LocalDate fechaFutura = LocalDate.now().plusDays(5);

        Reserva r1 = new Reserva("101", "Ana", fechaFutura); // 3 letras
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", r1.getMensaje());

        Reserva r2 = new Reserva("101", "Lu", fechaFutura); // 2 letras
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", r2.getMensaje());
    }

}
