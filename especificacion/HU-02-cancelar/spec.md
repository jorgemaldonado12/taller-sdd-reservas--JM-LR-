# HU-02 · Cancelar una reserva

*Como* estudiante *quiero* cancelar una reserva de laboratorio *para* liberar el horario cuando ya no necesito practicar.

## Criterios de aceptación

- *CA-06 · Cancelación a tiempo.* Dada una reserva activa del estudiante, cuando solicita cancelarla con anticipación suficiente, entonces el sistema cancela la reserva.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?]
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
- *CA-07 · Cancelación tardía.* Dada una reserva activa, cuando el estudiante intenta cancelarla fuera del plazo permitido, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».
- *CA-08 · Reserva de otra persona.* Dado que existe una reserva registrada a nombre de otro estudiante, cuando un estudiante intenta cancelarla, entonces el sistema [COMPLETAR].
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]
- *CA-09 · Reserva inexistente.* Dado un identificador de reserva que no existe, cuando se solicita cancelar, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».

## Fuera de alcance

- Cancelaciones automáticas por inasistencia o reprogramación de horarios.
