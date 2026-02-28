package co.edu.uniquindio.gestionempleados.dto.empleado;

import co.edu.uniquindio.gestionempleados.domain.Empleado;

public record EmpleadoDTO(
            String id,
            String nombre,
            String cargo
) {
    public static EmpleadoDTO fromEntity(Empleado empleado) {
        return new EmpleadoDTO(
                empleado.getId(),
                empleado.getNombre(),
                empleado.getCargo()
        );
    }
}
