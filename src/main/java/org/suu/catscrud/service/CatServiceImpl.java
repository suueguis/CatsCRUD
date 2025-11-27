package org.suu.catscrud.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.suu.catscrud.dto.CatDTO;
import org.suu.catscrud.entity.Cat;
import org.suu.catscrud.exception.ApiException;
import org.suu.catscrud.mapper.CatMapper;
import org.suu.catscrud.repository.CatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CatServiceImpl implements CatService {

    private final CatRepository repository;
    private final CatMapper mapper;

    @Override
    public CatDTO create(CatDTO dto) {
        log.info("Creando gato: {}", dto);
        Cat saved = repository.save(mapper.toEntity(dto));
        return mapper.toDTO(saved);
    }

    @Override
    public CatDTO update(Long id, CatDTO dto) {
        log.info("Actualizando gato con id {}", id);

        Cat cat = repository.findById(id)
                .orElseThrow(() -> new ApiException("Gato no encontrado"));

        cat.setName(dto.name());
        cat.setAge(dto.age());
        cat.setBreed(dto.breed());

        Cat updated = repository.save(cat);
        return mapper.toDTO(updated);
    }

    @Override
    public CatDTO getById(Long id) {
        log.info("Buscando gato con id {}", id);

        Cat cat = repository.findById(id)
                .orElseThrow(() -> new ApiException("Gato no encontrado"));

        return mapper.toDTO(cat);
    }

    @Override
    public List<CatDTO> getAll() {
        log.info("Listando todos los gatos");
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    public void delete(Long id) {
        log.info("Eliminando gato con id {}", id);

        if (!repository.existsById(id)) {
            throw new ApiException("Gato no encontrado");
        }

        repository.deleteById(id);
    }
}
