package core.ejercicio01.repository;

import core.ejercicio01.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Integer> {
    Alumno findById(Long id);
    List<Alumno> findByNombre(String nombre);
    List<Alumno> findByApellidoPaterno(String apellido);
    List<Alumno> findByApellidoMaterno(String apellido);
    List<Alumno> findByEdad(int edad);
    List<Alumno> findByCorreo(String correo);
    List<Alumno> findByTelefono(String telefono);
    void deleteById(Long id);
}
