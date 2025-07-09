package com.kinopoisk.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MovieCreateDto {

    @NotBlank(message = "Название фильма обязательно")
    private String title;

    private String description;

    @Min(value = 1888, message = "Год не может быть раньше 1888")
    @Max(value = 2100, message = "Год слишком далёкий в будущем")
    private Integer releaseYear;

    private String genre;

    private String director;

    @DecimalMin(value = "0.0", message = "Рейтинг не может быть меньше 0")
    @DecimalMax(value = "10.0", message = "Рейтинг не может быть больше 10")
    private Double rating;
}
