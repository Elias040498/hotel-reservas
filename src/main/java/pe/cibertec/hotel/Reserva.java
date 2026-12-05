package pe.cibertec.hotel;

import java.time.LocalDate;

public class Reserva {
    private String numeroHabitacion;
    private String nombreCliente;
    private LocalDate fechaReserva;
    private String mensaje;

    public Reserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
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

        this.numeroHabitacion = numeroHabitacion;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
        this.mensaje = "El registro ha sido exitoso";
    }

    private boolean esNombreValido(String nombre) {
        if (nombre == null || nombre.trim().length() < 4) return false;
        // Verificar que tenga al menos 4 letras
        int letras = 0;
        for (char c : nombre.toCharArray()) {
            if (Character.isLetter(c)) letras++;
        }
        return letras >= 4;
    }
}


