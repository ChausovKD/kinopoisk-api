package com.kinopoisk.repository;

import com.kinopoisk.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieJpaRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByGenreIgnoreCase(String genre);

    List<Movie> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT m FROM Movie m WHERE m.rating >= :minRating ORDER BY m.rating DESC")
    List<Movie> findTopRated(@Param("minRating") Double minRating);

    @Query(value = "SELECT * FROM movies WHERE director ILIKE %:director%", nativeQuery = true)
    List<Movie> findByDirectorNative(@Param("director") String director);
}
