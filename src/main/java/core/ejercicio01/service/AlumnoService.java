package core.ejercicio01.service;

import core.ejercicio01.model.Alumno;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AlumnoService {

    //Create
    void save(Alumno alumno);

    //Read
    Alumno findById(Long id);
    List<Alumno> findAll();
    List<Alumno> findByNombre(String nombre);
    List<Alumno> findByApellidoPaterno(String apellido);
    List<Alumno> findByApellidoMaterno(String apellido);
    List<Alumno> findByEdad(int edad);
    List<Alumno> findByCorreo(String correo);
    List<Alumno> findByTelefono(String telefono);

    //Update
    Alumno update(Alumno alumno);
    Alumno updateField(Long id, String field, String value);

    //Delete
    void delete(Long id);
    Alumno create(Alumno alumno);
}
