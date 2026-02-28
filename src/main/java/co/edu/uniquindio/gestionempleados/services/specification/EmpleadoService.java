package co.edu.uniquindio.gestionempleados.services.specification;

import co.edu.uniquindio.gestionempleados.dto.empleado.CrearEmpleadoDTO;
import co.edu.uniquindio.gestionempleados.dto.empleado.EmpleadoDTO;

public interface EmpleadoService {
    EmpleadoDTO crearEmpleado(CrearEmpleadoDTO empleado);
    EmpleadoDTO obtenerEmpleado(String id);
}
