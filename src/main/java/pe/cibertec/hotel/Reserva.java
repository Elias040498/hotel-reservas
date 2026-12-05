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

        this.numeroHabitacion = numeroHabitacion;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
        this.mensaje = "El registro ha sido exitoso";
    }

    private boolean esHabitacionValida(String numero) {
        if (numero == null || numero.length() != 3) return false;
        char primerCaracter = numero.charAt(0);
        if (primerCaracter != '1' && primerCaracter != '2' && primerCaracter != '3') return false;
        return Character.isDigit(numero.charAt(1)) && Character.isDigit(numero.charAt(2));
    }

    public String getMensaje() {
        return mensaje;
    }
}


