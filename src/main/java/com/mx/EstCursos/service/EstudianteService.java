package com.mx.EstCursos.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.EstCursos.dao.ICursoDao;
import com.mx.EstCursos.dao.IEstudianteDao;
import com.mx.EstCursos.dominio.Curso;
import com.mx.EstCursos.dominio.Estudiante;
import com.mx.EstCursos.dto.CursoRequestDTO;
import com.mx.EstCursos.dto.EstudianteRequestDTO;

import com.mx.EstCursos.dto.EstudianteResponseDTO;

@Service
public class EstudianteService {
	
	private final IEstudianteDao estudianteDao;
    private final ICursoDao cursoDao;
    private final ModelMapper modelMapper;


    public EstudianteService(IEstudianteDao estudianteDao, ICursoDao cursoDao, ModelMapper modelMapper) {
        this.estudianteDao = estudianteDao;
        this.cursoDao = cursoDao;
        this.modelMapper = modelMapper;
    }

    @Transactional
    public void guardar(EstudianteRequestDTO dto) {
        // Cumplimos el requisito: usamos ModelMapper para los datos básicos
        Estudiante estudiante = modelMapper.map(dto, Estudiante.class);
        
        if (dto.getCursos() != null) {
            Set<Curso> cursosReal = new HashSet<>();
            for (CursoRequestDTO cDto : dto.getCursos()) {
                // Buscamos el curso real para que JPA lo reconozca
                cursoDao.findById(cDto.getId()).ifPresent(cursosReal::add);
            }
            // Seteamos la colección real
            estudiante.setCursos(cursosReal);
        }
        estudianteDao.save(estudiante);
    }

    public List<EstudianteResponseDTO> listar() {
        List<Estudiante> estudiantes = (List<Estudiante>) estudianteDao.findAll();
        
        return estudiantes.stream().map(estudiante -> {
            // Mapeamos el estudiante (incluyendo su Set de cursos)
            EstudianteResponseDTO dto = modelMapper.map(estudiante, EstudianteResponseDTO.class);
            return dto;
        }).collect(Collectors.toList());
    }

    public EstudianteResponseDTO buscarPorId(Integer id) {
        return estudianteDao.findById(id)
                .map(e -> modelMapper.map(e, EstudianteResponseDTO.class))
                .orElse(null);
    }

    public void editar(EstudianteRequestDTO dto, Integer id) {
        if (estudianteDao.existsById(id)) {
            Estudiante estudiante = modelMapper.map(dto, Estudiante.class);
            estudiante.setId(id);
            estudianteDao.save(estudiante);
        }
    }

 
    public void eliminar(Integer id) {
        estudianteDao.deleteById(id);
    }

}
