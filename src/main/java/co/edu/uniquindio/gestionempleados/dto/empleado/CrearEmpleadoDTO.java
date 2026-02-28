package co.edu.uniquindio.gestionempleados.dto.empleado;

import co.edu.uniquindio.gestionempleados.domain.Empleado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public record CrearEmpleadoDTO(
        @NotBlank @NotNull @Length(max = 100)String nombre,
        @NotBlank @NotNull String cargo
) {
    public Empleado toEntity() {
        return new Empleado(null, nombre, cargo);
    }
}
