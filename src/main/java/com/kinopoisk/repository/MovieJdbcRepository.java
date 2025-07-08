package com.kinopoisk.repository;

import com.kinopoisk.entity.Movie;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MovieJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Movie> movieRowMapper = (rs, rowNum) -> Movie.builder()
            .id(rs.getLong("id"))
            .title(rs.getString("title"))
            .description(rs.getString("description"))
            .releaseYear(rs.getObject("release_year", Integer.class))
            .genre(rs.getString("genre"))
            .director(rs.getString("director"))
            .rating(rs.getObject("rating", Double.class))
            .build();

    public List<Movie> findAll() {
        String sql = "SELECT * FROM movies ORDER BY id";
        return jdbcTemplate.query(sql, movieRowMapper);
    }

    public Optional<Movie> findById(Long id) {
        String sql = "SELECT * FROM movies WHERE id = ?";
        return jdbcTemplate.query(sql, movieRowMapper, id)
                .stream()
                .findFirst();
    }

    public List<Movie> findByDirector(String director) {
        String sql = "SELECT * FROM movies WHERE LOWER(director) LIKE LOWER(?)";
        return jdbcTemplate.query(sql, movieRowMapper, "%" + director + "%");
    }

    public List<Movie> findByYearRange(int fromYear, int toYear) {
        String sql = "SELECT * FROM movies WHERE release_year BETWEEN ? AND ? ORDER BY release_year";
        return jdbcTemplate.query(sql, movieRowMapper, fromYear, toYear);
    }

    public List<Movie> findTopRated(int limit) {
        String sql = "SELECT * FROM movies WHERE rating IS NOT NULL ORDER BY rating DESC LIMIT ?";
        return jdbcTemplate.query(sql, movieRowMapper, limit);
    }

    public Movie save(Movie movie) {
        String sql = """
                INSERT INTO movies (title, description, release_year, genre, director, rating)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getDescription());
            ps.setObject(3, movie.getReleaseYear());
            ps.setString(4, movie.getGenre());
            ps.setString(5, movie.getDirector());
            ps.setObject(6, movie.getRating());
            return ps;
        }, keyHolder);

        Long generatedId = ((Number) keyHolder.getKeys().get("id")).longValue();
        movie.setId(generatedId);
        return movie;
    }

    public void update(Movie movie) {
        String sql = """
                UPDATE movies
                SET title = ?, description = ?, release_year = ?, genre = ?, director = ?, rating = ?
                WHERE id = ?
                """;
        jdbcTemplate.update(sql,
                movie.getTitle(),
                movie.getDescription(),
                movie.getReleaseYear(),
                movie.getGenre(),
                movie.getDirector(),
                movie.getRating(),
                movie.getId()
        );
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM movies WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
