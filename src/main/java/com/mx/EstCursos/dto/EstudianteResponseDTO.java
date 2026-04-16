package com.mx.EstCursos.dto;

import java.util.List;
import java.util.Set;

import lombok.Data;

@Data
public class EstudianteResponseDTO {
	
	private Integer id;
    private String nombre;
    private Integer edad;
    
    private Set<CursoResponseDTO> cursos;}