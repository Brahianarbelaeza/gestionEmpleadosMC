package co.edu.uniquindio.gestionempleados.services.implementation;

import co.edu.uniquindio.gestionempleados.domain.Empleado;
import co.edu.uniquindio.gestionempleados.dto.empleado.CrearEmpleadoDTO;
import co.edu.uniquindio.gestionempleados.dto.empleado.InfoEmpleadoDTO;
import co.edu.uniquindio.gestionempleados.repositories.EmpleadoRepo;
import co.edu.uniquindio.gestionempleados.services.specification.empleadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class IEmpleadoServices implements empleadoService {

    private final EmpleadoRepo empleadoRepo;

    /**
     * Crea un nuevo empleado.
     * @param empleado el DTO del empleado a crear
     * @return el ID del empleado creado
     */
    @Override
    public String crearEmpleado(CrearEmpleadoDTO empleado) throws Exception {
        Empleado nuevoEmpleado = new Empleado();
        nuevoEmpleado.setNombre(empleado.nombre());
        nuevoEmpleado.setCargo(empleado.cargo());
        Empleado empleadoCreado = empleadoRepo.save(nuevoEmpleado);
        return empleadoCreado.getId();
    }
    /**
     * Busca un usuario por su ID.
     * @param id el ID del usuario
     * @return el empleado encontrado
     */
    @Override
    public InfoEmpleadoDTO obtenerEmpleado(String id) throws Exception {
        Optional<Empleado> optionalCuenta = empleadoRepo.findById(id);
        if(optionalCuenta.isEmpty()){
            throw new Exception("No se encontró el usuario con el id "+id);
        }
        Empleado empleadoEncontrado = optionalCuenta.get();
        return new InfoEmpleadoDTO(empleadoEncontrado.getId(),
                empleadoEncontrado.getNombre(),
                empleadoEncontrado.getCargo());
    }
}
