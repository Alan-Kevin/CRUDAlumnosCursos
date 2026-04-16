package com.mx.EstCursos.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.EstCursos.dominio.Estudiante;

public interface IEstudianteDao extends JpaRepository<Estudiante, Integer>{
	

}
