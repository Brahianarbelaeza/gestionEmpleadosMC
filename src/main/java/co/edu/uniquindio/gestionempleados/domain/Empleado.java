package co.edu.uniquindio.gestionempleados.domain;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("empleadosa")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Empleado {
    @Id
    @EqualsAndHashCode.Include
    private String id;
    private String nombre;
    private String cargo;
}
