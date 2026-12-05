package pe.cibertec.hotel;

import java.time.LocalDate;

public class Reserva {
    private String numeroHabitacion;
    private String nombreCliente;
    private LocalDate fechaReserva;
    private String mensaje;

    public Reserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        // Validar campos vacíos
        if (numeroHabitacion == null || numeroHabitacion.isBlank() ||
                nombreCliente == null || nombreCliente.isBlank() ||
                fechaReserva == null) {
            this.mensaje = "Debe ingresar los datos requeridos";
            return;
        }

        // Validar número de habitación
        if (!esHabitacionValida(numeroHabitacion)) {
            this.mensaje = "Ingrese una habitación valida";
            return;
        }

        // Validar nombre del cliente
        if (!esNombreValido(nombreCliente)) {
            this.mensaje = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
            return;
        }

        // Validar fecha de reserva
        if (!esFechaValida(fechaReserva)) {
            this.mensaje = "Debe ingresar una fecha valida";
            return;
        }

        this.numeroHabitacion = numeroHabitacion;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
        this.mensaje = "El registro ha sido exitoso";
    }

    private boolean esFechaValida(LocalDate fecha) {
        LocalDate hoy = LocalDate.now();
        return fecha.isAfter(hoy);
    }

}


