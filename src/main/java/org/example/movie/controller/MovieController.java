package org.example.movie.controller;

import lombok.RequiredArgsConstructor;
import org.example.movie.dto.request.MovieRequestDto;
import org.example.movie.dto.response.MovieResponseDto;
import org.example.movie.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    @GetMapping("{movieId}")
    public ResponseEntity<MovieResponseDto> getMovieById(@PathVariable Long movieId) {
        return ResponseEntity.ok(movieService.getMovieById(movieId));
    }

    @GetMapping
    public ResponseEntity<List<MovieResponseDto>> getAllMovies() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @PostMapping
    public ResponseEntity<MovieResponseDto> addMovie(MovieRequestDto request) {
        return ResponseEntity.ok(movieService.createMovie(request));
    }

    @PutMapping("/update/{movieId}")
    public ResponseEntity<MovieResponseDto> updateMovie(
            @PathVariable Long movieId,
            @RequestBody MovieRequestDto request) {
        return ResponseEntity.ok(movieService.updateMovie(movieId, request));
    }

    @DeleteMapping("/delete/{movieId}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long movieId) {
        movieService.deleteMovie(movieId);
        return ResponseEntity.ok().build();
    }
}
