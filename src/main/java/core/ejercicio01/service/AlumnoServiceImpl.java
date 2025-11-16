package core.ejercicio01.service;

import core.ejercicio01.model.Alumno;
import core.ejercicio01.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        return alumnoRepository.findById(id);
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
        Alumno alumnoUpdate = alumnoRepository.findById(id);
        if (alumnoUpdate != null) {
            if (field.equals("nombre")) alumnoUpdate.setNombre(value);
            if (field.equals("apellidoPaterno")) alumnoUpdate.setApellidoPaterno(value);
            if (field.equals("apellidoMaterno")) alumnoUpdate.setApellidoMaterno(value);
            if (field.equals("edad")) alumnoUpdate.setEdad(Integer.parseInt(value));
            if (field.equals("correo")) alumnoUpdate.setCorreo(value);
            if (field.equals("telefono")) alumnoUpdate.setTelefono(value);
            // No explicit save needed: managed entity is updated and flushed at transaction commit
        }
        return alumnoUpdate;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        alumnoRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Alumno create(Alumno alumno) {
        return alumnoRepository.save(alumno);
    }
}
