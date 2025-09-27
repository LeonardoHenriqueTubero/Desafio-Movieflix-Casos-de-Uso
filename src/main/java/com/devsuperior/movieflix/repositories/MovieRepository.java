package com.devsuperior.movieflix.repositories;

import com.devsuperior.movieflix.entities.Genre;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query(value = """
        SELECT obj FROM Movie obj
        WHERE (:genreId IS NULL OR obj.genre.id = :genreId)
    """, countQuery = """
        SELECT COUNT(*) FROM Movie obj
        WHERE (:genreId IS NULL OR obj.genre.id = :genreId)
    """)
    Page<Movie> searchMovieByGenreId(Long genreId, Pageable pageable);

    @Query(value = """
    SELECT obj.reviews FROM Movie obj
    WHERE obj.id = :movieId
    """, countQuery = """
    SELECT COUNT(*) FROM Movie obj
    WHERE obj.id = :movieId
    """)
    Page<Review> searchReviewsFromMovies(Long movieId, Pageable pageable);
}
