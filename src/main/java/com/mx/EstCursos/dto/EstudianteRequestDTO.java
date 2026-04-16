package com.mx.EstCursos.dto;

import java.util.List;
import java.util.Set;

import lombok.Data;

@Data
public class EstudianteRequestDTO {
	
	private String nombre;
    private Integer edad;
    private Set<CursoRequestDTO> cursos;
}
