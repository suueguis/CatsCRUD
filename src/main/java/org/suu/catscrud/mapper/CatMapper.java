package org.suu.catscrud.mapper;

import org.suu.catscrud.dto.CatDTO;
import org.suu.catscrud.entity.Cat;
import org.springframework.stereotype.Component;

@Component
public class CatMapper {

    public CatDTO toDTO(Cat cat) {
        return new CatDTO(
                cat.getId(),
                cat.getName(),
                cat.getAge(),
                cat.getBreed()
        );
    }

    public Cat toEntity(CatDTO dto) {
        return Cat.builder()
                .id(dto.id())
                .name(dto.name())
                .age(dto.age())
                .breed(dto.breed())
                .build();
    }
}
