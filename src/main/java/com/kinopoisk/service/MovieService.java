package com.kinopoisk.service;

import com.kinopoisk.dto.MovieCreateDto;
import com.kinopoisk.dto.MovieResponseDto;
import com.kinopoisk.entity.Movie;
import com.kinopoisk.exception.MovieNotFoundException;
import com.kinopoisk.repository.MovieJdbcRepository;
import com.kinopoisk.repository.MovieJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieJpaRepository jpaRepository;
    private final MovieJdbcRepository jdbcRepository;

    @Transactional
    public MovieResponseDto createWithJpa(MovieCreateDto dto) {
        Movie saved = jpaRepository.save(toEntity(dto));
        return toDto(saved);
    }

    @Transactional
    public MovieResponseDto updateWithJpa(Long id, MovieCreateDto dto) {
        Movie existing = jpaRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException("Фильм не найден: id=" + id));

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setReleaseYear(dto.getReleaseYear());
        existing.setGenre(dto.getGenre());
        existing.setDirector(dto.getDirector());
        existing.setRating(dto.getRating());

        return toDto(existing);
    }

    @Transactional
    public void deleteWithJpa(Long id) {
        if (!jpaRepository.existsById(id)) {
            throw new MovieNotFoundException("Фильм не найден: id=" + id);
        }
        jpaRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public MovieResponseDto getByIdWithJpa(Long id) {
        return jpaRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new MovieNotFoundException("Фильм не найден: id=" + id));
    }

    @Transactional(readOnly = true)
    public List<MovieResponseDto> searchByTitle(String title) {
        return jpaRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<MovieResponseDto> getByGenre(String genre) {
        return jpaRepository.findByGenreIgnoreCase(genre)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<MovieResponseDto> getTopRatedJpa(Double minRating) {
        return jpaRepository.findTopRated(minRating)
                .stream()
                .map(this::toDto)
                .toList();
    }

    public List<MovieResponseDto> getAllWithJdbc() {
        return jdbcRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public MovieResponseDto getByIdWithJdbc(Long id) {
        return jdbcRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new MovieNotFoundException("Фильм не найден: id=" + id));
    }

    public MovieResponseDto createWithJdbc(MovieCreateDto dto) {
        Movie saved = jdbcRepository.save(toEntity(dto));
        return toDto(saved);
    }

    public MovieResponseDto updateWithJdbc(Long id, MovieCreateDto dto) {
        Movie existing = jdbcRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException("Фильм не найден: id=" + id));

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setReleaseYear(dto.getReleaseYear());
        existing.setGenre(dto.getGenre());
        existing.setDirector(dto.getDirector());
        existing.setRating(dto.getRating());

        jdbcRepository.update(existing);
        return toDto(existing);
    }

    public void deleteWithJdbc(Long id) {
        jdbcRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException("Фильм не найден: id=" + id));
        jdbcRepository.deleteById(id);
    }

    public List<MovieResponseDto> getByDirector(String director) {
        return jdbcRepository.findByDirector(director)
                .stream()
                .map(this::toDto)
                .toList();
    }

    public List<MovieResponseDto> getByYearRange(int fromYear, int toYear) {
        return jdbcRepository.findByYearRange(fromYear, toYear)
                .stream()
                .map(this::toDto)
                .toList();
    }

    public List<MovieResponseDto> getTopRatedJdbc(int limit) {
        return jdbcRepository.findTopRated(limit)
                .stream()
                .map(this::toDto)
                .toList();
    }

    private Movie toEntity(MovieCreateDto dto) {
        return Movie.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .releaseYear(dto.getReleaseYear())
                .genre(dto.getGenre())
                .director(dto.getDirector())
                .rating(dto.getRating())
                .build();
    }

    private MovieResponseDto toDto(Movie movie) {
        return MovieResponseDto.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .description(movie.getDescription())
                .releaseYear(movie.getReleaseYear())
                .genre(movie.getGenre())
                .director(movie.getDirector())
                .rating(movie.getRating())
                .build();
    }
}
