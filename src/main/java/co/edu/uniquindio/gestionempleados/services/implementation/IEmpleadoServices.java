package co.edu.uniquindio.gestionempleados.services.implementation;

import co.edu.uniquindio.gestionempleados.domain.Empleado;
import co.edu.uniquindio.gestionempleados.dto.empleado.CrearEmpleadoDTO;
import co.edu.uniquindio.gestionempleados.dto.empleado.EmpleadoDTO;
import co.edu.uniquindio.gestionempleados.repositories.EmpleadoRepo;
import co.edu.uniquindio.gestionempleados.services.specification.EmpleadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class IEmpleadoServices implements EmpleadoService {

    private final EmpleadoRepo empleadoRepo;

    /**
     * Crea un nuevo empleado.
     * @param crearEmpleadoDTO el DTO del empleado a crear
     * @return el EmpleadoDTO con la información del nuevo empleado
     */
    @Override
    public EmpleadoDTO crearEmpleado(CrearEmpleadoDTO crearEmpleadoDTO){
        Empleado nuevoEmpleado = crearEmpleadoDTO.toEntity();
        empleadoRepo.save(nuevoEmpleado);
        return EmpleadoDTO.fromEntity(nuevoEmpleado);
    }
    /**
     * Busca un usuario por su ID.
     * @param id el ID del usuario
     * @return el empleado encontrado
     */
    @Override
    public EmpleadoDTO obtenerEmpleado(String id) {
        Optional<Empleado> optionalCuenta = empleadoRepo.findById(id);
        if(optionalCuenta.isEmpty()){
            try {
                throw new Exception("No se encontró el empleado con el id " + id);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        Empleado empleadoEncontrado = optionalCuenta.get();
        return EmpleadoDTO.fromEntity(empleadoEncontrado);
    }
}
