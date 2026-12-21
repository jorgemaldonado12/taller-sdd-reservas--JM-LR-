package reservas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.time.LocalDateTime;
import org.junit.Test;

public class CancelarTest {

    @Test
    public void cancelacionAUnHoraExactaLiberaLaboratorioYCupo() {
        // Verifica: CA-06
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 22, 10, 0);
        Reserva r1 = servicio.reservar("ana", "Lab-1", inicio, 1);
        servicio.reservar("ana", "Lab-2", LocalDateTime.of(2026, 12, 22, 12, 0), 1);

        servicio.cancelar(r1.getId(), "ana", inicio.minusHours(1));

        assertTrue(servicio.estaLibre("Lab-1", inicio, inicio.plusHours(1)));
        Reserva r3 = servicio.reservar("ana", "Lab-3", LocalDateTime.of(2026, 12, 22, 14, 0), 1);
        assertNotNull(r3);
    }

    @Test
    public void cancelacionTardiaSeRechazaConMensajeExacto() {
        // Verifica: CA-07
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 22, 10, 0);
        Reserva r = servicio.reservar("ana", "Lab-1", inicio, 1);

        try {
            servicio.cancelar(r.getId(), "ana", inicio.minusMinutes(59));
            fail("Se esperaba excepción por cancelación tardía");
        } catch (RuntimeException ex) {
            assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación", ex.getMessage());
        }
    }

    @Test
    public void cancelarReservaDeOtroEstudianteSeRechazaConMensajeExacto() {
        // Verifica: CA-08
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 22, 10, 0);
        Reserva r = servicio.reservar("ana", "Lab-1", inicio, 1);

        try {
            servicio.cancelar(r.getId(), "luis", inicio.minusHours(2));
            fail("Se esperaba excepción por reserva de otro estudiante");
        } catch (RuntimeException ex) {
            assertEquals("Solo quien hizo la reserva puede cancelarla", ex.getMessage());
        }
    }

    @Test
    public void cancelarReservaInexistenteSeRechazaConMensajeExacto() {
        // Verifica: CA-09
        ServicioReservas servicio = new ServicioReservas();

        try {
            servicio.cancelar(9999, "ana", LocalDateTime.of(2026, 12, 22, 8, 0));
            fail("Se esperaba excepción por reserva inexistente");
        } catch (RuntimeException ex) {
            assertEquals("La reserva no existe", ex.getMessage());
        }
    }
}
