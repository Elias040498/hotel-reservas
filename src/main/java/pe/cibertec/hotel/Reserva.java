package pe.cibertec.hotel;

import java.time.LocalDate;

public class Reserva {
    private String numeroHabitacion;
    private String nombreCliente;
    private LocalDate fechaReserva;
    private String mensaje;

    public Reserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        this.numeroHabitacion = numeroHabitacion;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
        this.mensaje = "El registro ha sido exitoso";
    }

    public String getMensaje() {
        return mensaje;
    }
}

