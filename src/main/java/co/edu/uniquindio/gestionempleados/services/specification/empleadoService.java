package co.edu.uniquindio.gestionempleados.services.specification;

import co.edu.uniquindio.gestionempleados.dto.empleado.CrearEmpleadoDTO;
import co.edu.uniquindio.gestionempleados.dto.empleado.InfoEmpleadoDTO;

public interface empleadoService {
    String crearEmpleado(CrearEmpleadoDTO empleado)throws Exception;
    InfoEmpleadoDTO obtenerEmpleado(String id)throws Exception;
}
