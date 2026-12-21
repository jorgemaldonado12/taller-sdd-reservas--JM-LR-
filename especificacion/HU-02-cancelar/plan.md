# Plan · HU-02 Cancelar una reserva

## Método en ServicioReservas

- Firma: `cancelar(int idReserva, String estudiante, LocalDateTime ahora)`
- La hora actual se recibe como parámetro `ahora` (nunca `LocalDateTime.now()`).
- Las reglas de negocio viven en `ServicioReservas`.

## Excepciones y rechazos por criterio

- **CA-06 · Cancelación a tiempo:** marca la reserva como cancelada si `ahora` está al menos 1 hora antes del inicio (incluyendo exactamente 1 hora antes), libera el laboratorio en ese horario y deja de contar para el límite de reservas del estudiante.
- **CA-07 · Cancelación tardía:** lanza `IllegalArgumentException` con el mensaje `Solo se puede cancelar con al menos 1 hora de anticipación`.
- **CA-08 · Reserva de otra persona:** lanza `SecurityException` o `IllegalArgumentException` (según convención de `ServicioReservas`) con el mensaje `Solo quien hizo la reserva puede cancelarla`.
- **CA-09 · Reserva inexistente:** lanza `NoSuchElementException` o `IllegalArgumentException` (según convención de `ServicioReservas`) con el mensaje `La reserva no existe`.
