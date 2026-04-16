package com.mx.EstCursos.service;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.EstCursos.dao.ICursoDao;
import com.mx.EstCursos.dominio.Curso;
import com.mx.EstCursos.dto.CursoRequestDTO;
import com.mx.EstCursos.dto.CursoResponseDTO;

@Service
public class CursoService {

    private final ICursoDao cursoDao;
    private final ModelMapper modelMapper;

    public CursoService(ICursoDao cursoDao, ModelMapper modelMapper) {
        this.cursoDao = cursoDao;
        this.modelMapper = modelMapper;
    }

    public List<CursoResponseDTO> listar() {
        List<Curso> cursos = (List<Curso>) cursoDao.findAll();
        return cursos.stream()
                .map(c -> modelMapper.map(c, CursoResponseDTO.class))
                .collect(Collectors.toList());
    }

    public CursoResponseDTO buscarPorId(Integer id) {
        return cursoDao.findById(id)
                .map(c -> modelMapper.map(c, CursoResponseDTO.class))
                .orElse(null);
    }

    public void guardar(CursoRequestDTO dto) {
        Curso curso = modelMapper.map(dto, Curso.class);
        cursoDao.save(curso);
    }

    public void editar(CursoRequestDTO dto, Integer id) {
        if (cursoDao.existsById(id)) {
            Curso curso = modelMapper.map(dto, Curso.class);
            curso.setId(id);
            cursoDao.save(curso);
        }
    }

    public void eliminar(Integer id) {
        cursoDao.deleteById(id);
    }
}