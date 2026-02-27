package co.edu.uniquindio.gestionempleados.repositories;

import co.edu.uniquindio.gestionempleados.domain.Empleado;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadoRepo extends MongoRepository<Empleado, String> {
}
