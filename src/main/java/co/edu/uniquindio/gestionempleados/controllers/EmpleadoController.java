package co.edu.uniquindio.gestionempleados.controllers;

import co.edu.uniquindio.gestionempleados.domain.Empleado;
import co.edu.uniquindio.gestionempleados.dto.empleado.CrearEmpleadoDTO;
import co.edu.uniquindio.gestionempleados.dto.empleado.EmpleadoDTO;
import co.edu.uniquindio.gestionempleados.services.specification.EmpleadoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/empleados")
public class EmpleadoController {
    private final EmpleadoService empleadoService;
    @PostMapping
    public ResponseEntity<EmpleadoDTO> crearEmpleado(@Valid @RequestBody CrearEmpleadoDTO empleadoDTO) {
        return ResponseEntity.ok(empleadoService.crearEmpleado(empleadoDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoDTO> obtenerEmpleado(@RequestParam @Positive String id) {
        return ResponseEntity.ok(empleadoService.obtenerEmpleado(id));
    }
}
