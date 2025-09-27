package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.repositories.ReviewRepository;
import com.devsuperior.movieflix.repositories.UserRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

    private final ReviewRepository repository;
    private final AuthService authService;
    private final MovieRepository movieRepository;

    @Autowired
    public ReviewService(ReviewRepository repository, AuthService authService, MovieRepository movieRepository) {
        this.repository = repository;
        this.authService = authService;
        this.movieRepository = movieRepository;
    }

    public ReviewDTO insert(ReviewDTO dto) {
        Review review = new Review();
        copyDtoToEntity(review, dto);

        review = repository.save(review);
        return new ReviewDTO(review);
    }

    private void copyDtoToEntity(Review entity, ReviewDTO dto) {
        User user = authService.authenticated();
        Movie movie = movieRepository.findById(dto.getMovieId()).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado"));
        entity.setText(dto.getText());
        entity.setMovie(movie);
        entity.setUser(user);
    }
}
