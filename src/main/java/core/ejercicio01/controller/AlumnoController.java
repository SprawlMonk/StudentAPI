package core.ejercicio01.controller;

import core.ejercicio01.model.Alumno;
import core.ejercicio01.service.AlumnoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Alumnos")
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
    public Alumno updateAlumno(@PathVariable Long id, @RequestBody Alumno Alumno) {
        Alumno alumnoUpdate = alumnoService.findById(id);
        return alumnoService.update(alumnoUpdate);
    }

    // PATCH (update selected fields)
    @PatchMapping("/{id}")
    public Alumno patchAlumno(@PathVariable Long id, @PathVariable String field, @RequestBody Alumno alumno) {
        Alumno updated = alumnoService.updateField(id, field, alumno.toString());
        return updated;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteAlumno(@PathVariable Long id) {
        alumnoService.delete(id);
    }

    // POST (JSON or XML)
    @PostMapping(consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public Alumno createStudent(@RequestBody Alumno alumno) {
        return alumnoService.create(alumno);
    }
}

