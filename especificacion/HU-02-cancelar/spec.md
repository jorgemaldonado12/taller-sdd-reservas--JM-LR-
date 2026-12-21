# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el horario cuando ya no necesito practicar.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dada una reserva activa del estudiante, cuando solicita cancelarla con al menos 1 hora de anticipación respecto al inicio (inclusive exactamente 1 hora antes), entonces el sistema cancela la reserva, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite de reservas del estudiante.
- **CA-07 · Cancelación tardía.** Dada una reserva activa, cuando el estudiante intenta cancelarla con menos de 1 hora de anticipación respecto al inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dada una reserva registrada a nombre de otro estudiante, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe, cuando se solicita cancelar, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Cancelaciones automáticas por inasistencia o reprogramación de horarios.
