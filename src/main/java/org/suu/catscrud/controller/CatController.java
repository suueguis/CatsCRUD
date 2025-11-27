package org.suu.catscrud.controller;

import lombok.RequiredArgsConstructor;
import org.suu.catscrud.dto.CatDTO;
import org.suu.catscrud.service.CatService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cats")
@RequiredArgsConstructor
public class CatController {

    private final CatService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CatDTO create(@RequestBody CatDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public CatDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<CatDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public CatDTO update(@PathVariable Long id, @RequestBody CatDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
