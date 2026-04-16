package com.mx.EstCursos.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.EstCursos.dto.EstudianteRequestDTO;
import com.mx.EstCursos.dto.EstudianteResponseDTO;
import com.mx.EstCursos.service.EstudianteService;

@RestController
@RequestMapping("estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public ResponseEntity<List<EstudianteResponseDTO>> listar() {
        List<EstudianteResponseDTO> lista = estudianteService.listar();
        if (lista.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> guardar(@RequestBody EstudianteRequestDTO dto) {
        estudianteService.guardar(dto);
        return new ResponseEntity<>("Estudiante creado con éxito", HttpStatus.CREATED);
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<EstudianteResponseDTO> buscarPorId(@PathVariable Integer id) {
        EstudianteResponseDTO dto = estudianteService.buscarPorId(id);
        if (dto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }


    @PutMapping("/{id}")
    public ResponseEntity<String> editar(@RequestBody EstudianteRequestDTO dto, @PathVariable Integer id) {
        // Verificamos si existe antes de intentar editar
        if (estudianteService.buscarPorId(id) == null) {
            return new ResponseEntity<>("No se encontró el estudiante con ID: " + id, HttpStatus.NOT_FOUND);
        }
        estudianteService.editar(dto, id);
        return new ResponseEntity<>("Estudiante actualizado correctamente", HttpStatus.OK);
    }

    // 5. ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {
        if (estudianteService.buscarPorId(id) == null) {
            return new ResponseEntity<>("El ID no existe", HttpStatus.NOT_FOUND);
        }
        estudianteService.eliminar(id);
        return new ResponseEntity<>("Estudiante eliminado con éxito", HttpStatus.OK);
    }
}