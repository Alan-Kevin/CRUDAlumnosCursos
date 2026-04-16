package com.mx.EstCursos.dto;

import lombok.Data;

@Data
public class CursoRequestDTO {
	
	private Integer id;
	private String nombre;
    private Integer duracion;
    private Double costo;

}
