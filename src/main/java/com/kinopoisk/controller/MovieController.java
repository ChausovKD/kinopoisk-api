package com.kinopoisk.controller;

import com.kinopoisk.dto.MovieCreateDto;
import com.kinopoisk.dto.MovieResponseDto;
import com.kinopoisk.service.MovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping("/jdbc")
    public List<MovieResponseDto> getAllJdbc() {
        return movieService.getAllWithJdbc();
    }

    @GetMapping("/jdbc/{id}")
    public MovieResponseDto getByIdJdbc(@PathVariable Long id) {
        return movieService.getByIdWithJdbc(id);
    }

    @PostMapping("/jdbc")
    @ResponseStatus(HttpStatus.CREATED)
    public MovieResponseDto createJdbc(@Valid @RequestBody MovieCreateDto dto) {
        return movieService.createWithJdbc(dto);
    }

    @PutMapping("/jdbc/{id}")
    public MovieResponseDto updateJdbc(@PathVariable Long id, @Valid @RequestBody MovieCreateDto dto) {
        return movieService.updateWithJdbc(id, dto);
    }

    @DeleteMapping("/jdbc/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJdbc(@PathVariable Long id) {
        movieService.deleteWithJdbc(id);
    }

    @GetMapping("/jdbc/director/{director}")
    public List<MovieResponseDto> getByDirector(@PathVariable String director) {
        return movieService.getByDirector(director);
    }

    @GetMapping("/jdbc/year-range")
    public List<MovieResponseDto> getByYearRange(
            @RequestParam int from,
            @RequestParam int to) {
        return movieService.getByYearRange(from, to);
    }

    @GetMapping("/jdbc/top-rated")
    public List<MovieResponseDto> getTopRatedJdbc(
            @RequestParam(defaultValue = "10") int limit) {
        return movieService.getTopRatedJdbc(limit);
    }

    @GetMapping("/jpa/{id}")
    public MovieResponseDto getByIdJpa(@PathVariable Long id) {
        return movieService.getByIdWithJpa(id);
    }

    @PostMapping("/jpa")
    @ResponseStatus(HttpStatus.CREATED)
    public MovieResponseDto createJpa(@Valid @RequestBody MovieCreateDto dto) {
        return movieService.createWithJpa(dto);
    }

    @PutMapping("/jpa/{id}")
    public MovieResponseDto updateJpa(@PathVariable Long id, @Valid @RequestBody MovieCreateDto dto) {
        return movieService.updateWithJpa(id, dto);
    }

    @DeleteMapping("/jpa/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJpa(@PathVariable Long id) {
        movieService.deleteWithJpa(id);
    }

    @GetMapping("/jpa/search")
    public List<MovieResponseDto> searchByTitle(@RequestParam String title) {
        return movieService.searchByTitle(title);
    }

    @GetMapping("/jpa/genre/{genre}")
    public List<MovieResponseDto> getByGenre(@PathVariable String genre) {
        return movieService.getByGenre(genre);
    }

    @GetMapping("/jpa/top-rated")
    public List<MovieResponseDto> getTopRatedJpa(
            @RequestParam(defaultValue = "7.0") Double minRating) {
        return movieService.getTopRatedJpa(minRating);
    }
}
