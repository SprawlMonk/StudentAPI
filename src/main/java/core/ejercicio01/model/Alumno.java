package core.ejercicio01.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "alumnos")
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    @Column(name = "apellido_paterno")
    @NotBlank(message = "El apellido paterno es obligatorio")
    private String apellidoPaterno;
    @Column(name = "apellido_materno")
    @NotBlank
    private String apellidoMaterno;
    private int edad;
    @Email(message = "El correo debe ser válido")
    private String correo;
    private String telefono;


    @Override
    public String toString() {
        return "Candidato: " + "\n" +
                "Id: " + id +
                "Nombre: " + nombre + "\n" +
                "ApellidoPaterno: " + apellidoPaterno + "\n" +
                "ApellidoMaterno: " + apellidoMaterno + "\n" +
                "Edad: " + edad + "\n" +
                "Correo: " + correo + "\n" +
                "Teléfono: " + telefono + "\n";

    }
}
