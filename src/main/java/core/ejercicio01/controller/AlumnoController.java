package core.ejercicio01.controller;

import core.ejercicio01.model.Alumno;
import core.ejercicio01.service.AlumnoService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;

    // GET all
    @GetMapping
    public List<Alumno> getAllAlumnos() {
        return alumnoService.findAll();
    }

    // GET by ID
    @GetMapping("/{id}")
    public Alumno getAlumnoById(@PathVariable Long id) {
        return alumnoService.findById(id);
    }

    // PUT (update all fields)
    @PutMapping("/{id}")
    public Alumno updateAlumno(@PathVariable Long id, @Valid @RequestBody Alumno alumno) {
        Alumno alumnoDB = alumnoService.findById(id);

        alumnoDB.setNombre(alumno.getNombre());
        alumnoDB.setApellidoPaterno(alumno.getApellidoPaterno());
        alumnoDB.setApellidoMaterno(alumno.getApellidoMaterno());
        alumnoDB.setCorreo(alumno.getCorreo());
        alumnoDB.setEdad(alumno.getEdad());
        alumnoDB.setTelefono(alumno.getTelefono());


        return alumnoService.update(alumnoDB);
    }

    @PatchMapping("/{id}/{field}")
    public Alumno patchAlumno(
            @PathVariable Long id,
            @PathVariable String field,
            @RequestBody Map<String, Object> body) {

        Object raw = body.get("value");
        if (raw == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The JSON body must contain a 'value' field.");
        }

        String newValue = raw.toString();
        return alumnoService.updateField(id, field, newValue);
    }


    // DELETE
    @DeleteMapping("/{id}")
    public void deleteAlumno(@PathVariable Long id) {
        alumnoService.delete(id);
    }

    // POST (JSON or XML)
    @PostMapping(consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public Alumno createStudent(@Valid @RequestBody Alumno alumno) {
        return alumnoService.create(alumno);
    }
}

