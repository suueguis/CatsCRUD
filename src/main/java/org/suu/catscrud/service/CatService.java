package org.suu.catscrud.service;

import org.suu.catscrud.dto.CatDTO;

import java.util.List;

public interface CatService {

    CatDTO create(CatDTO dto);

    CatDTO update(Long id, CatDTO dto);

    CatDTO getById(Long id);

    List<CatDTO> getAll();

    void delete(Long id);
}
