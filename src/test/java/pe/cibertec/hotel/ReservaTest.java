package pe.cibertec.hotel;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    @DisplayName("Caso 1: Registro exitoso con datos válidos")
    void shouldRegisterSuccessfullyWithValidData() {
        LocalDate fechaFutura = LocalDate.now().plusDays(5);
        Reserva reserva = new Reserva("101", "Juan Perez", fechaFutura);
        assertEquals("El registro ha sido exitoso", reserva.getMensaje());
    }
}
