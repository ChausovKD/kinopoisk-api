package com.kinopoisk.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MovieResponseDto {

    private Long id;
    private String title;
    private String description;
    private Integer releaseYear;
    private String genre;
    private String director;
    private Double rating;
}
