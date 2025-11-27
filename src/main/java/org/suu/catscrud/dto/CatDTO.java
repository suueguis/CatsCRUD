package org.suu.catscrud.dto;

import jakarta.validation.constraints.*;

public record CatDTO(

        Long id,

        @NotBlank(message = "El nombre es obligatorio")
        String name,

        @NotNull(message = "La edad es obligatoria")
        @Min(value = 0, message = "La edad no puede ser negativa")
        Integer age,

        @NotBlank(message = "La raza es obligatoria")
        String breed
) {}
