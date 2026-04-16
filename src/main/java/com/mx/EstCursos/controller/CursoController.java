package com.mx.EstCursos.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.EstCursos.dto.CursoRequestDTO;
import com.mx.EstCursos.dto.CursoResponseDTO;
import com.mx.EstCursos.service.CursoService;

@RestController
@RequestMapping("cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public ResponseEntity<List<CursoResponseDTO>> listar() {
        List<CursoResponseDTO> lista = cursoService.listar();
        if (lista.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> guardar(@RequestBody CursoRequestDTO dto) {
        cursoService.guardar(dto);
        return new ResponseEntity<>("Curso creado exitosamente", HttpStatus.CREATED);
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<CursoResponseDTO> buscarPorId(@PathVariable Integer id) {
        CursoResponseDTO dto = cursoService.buscarPorId(id);
        if (dto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<String> editar(@RequestBody CursoRequestDTO dto, @PathVariable Integer id) {
        if (cursoService.buscarPorId(id) == null) {
            return new ResponseEntity<>("Curso no encontrado con ID: " + id, HttpStatus.NOT_FOUND);
        }
        cursoService.editar(dto, id);
        return new ResponseEntity<>("Curso actualizado correctamente", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {
        if (cursoService.buscarPorId(id) == null) {
            return new ResponseEntity<>("No se puede eliminar: ID no existe", HttpStatus.NOT_FOUND);
        }
        cursoService.eliminar(id);
        return new ResponseEntity<>("Curso eliminado correctamente", HttpStatus.OK);
    }
}