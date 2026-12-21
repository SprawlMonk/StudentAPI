package core.ejercicio01.service;

import core.ejercicio01.model.Alumno;
import core.ejercicio01.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AlumnoServiceImpl implements AlumnoService {

    private AlumnoRepository alumnoRepository;

    public AlumnoServiceImpl(@Autowired AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    @Override
    @Transactional
    public void save(Alumno alumno) {
        alumnoRepository.save(alumno);
    }

    @Override
    @Transactional(readOnly = true)
    public Alumno findById(Long id) {
        return alumnoRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el alumno " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Alumno> findAll() {
        return alumnoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Alumno> findByNombre(String nombre) {
        return alumnoRepository.findByNombre(nombre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Alumno> findByApellidoPaterno(String apellido) {
        return alumnoRepository.findByApellidoPaterno(apellido);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Alumno> findByApellidoMaterno(String apellido) {
        return alumnoRepository.findByApellidoMaterno(apellido);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Alumno> findByEdad(int edad) {
        return alumnoRepository.findByEdad(edad);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Alumno> findByCorreo(String correo) {
        return alumnoRepository.findByCorreo(correo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Alumno> findByTelefono(String telefono) {
        return alumnoRepository.findByTelefono(telefono);
    }

    @Override
    @Transactional
    public Alumno update(Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    @Override
    @Transactional
    public Alumno updateField(Long id, String field, String value) {
        Alumno alumnoUpdate = findById(id);
        switch (field) {
            case "nombre" -> alumnoUpdate.setNombre(value);
            case "apellidoPaterno" -> alumnoUpdate.setApellidoPaterno(value);
            case "apellidoMaterno" -> alumnoUpdate.setApellidoMaterno(value);
            case "edad" -> alumnoUpdate.setEdad(parseEdad(value));
            case "correo" -> alumnoUpdate.setCorreo(value);
            case "telefono" -> alumnoUpdate.setTelefono(value);
            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Campo desconocido: " + field);
        }
        // No explicit save needed: managed entity is updated and flushed at transaction commit
        return alumnoUpdate;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        alumnoRepository.delete(findById(id));
    }

    @Override
    @Transactional
    public Alumno create(Alumno alumno) {
        alumno.setId(null); // el id lo asigna la base; así un POST no sobrescribe a otro alumno
        return alumnoRepository.save(alumno);
    }

    private int parseEdad(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La edad debe ser un número entero");
        }
    }
}
