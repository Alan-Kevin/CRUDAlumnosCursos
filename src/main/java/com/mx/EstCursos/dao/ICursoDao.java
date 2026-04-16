package com.mx.EstCursos.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.EstCursos.dominio.Curso;

public interface ICursoDao extends JpaRepository<Curso,Integer>{
	

}
