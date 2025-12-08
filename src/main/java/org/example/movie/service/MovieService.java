package org.example.movie.service;

import lombok.RequiredArgsConstructor;
import org.example.movie.dto.request.MovieRequestDto;
import org.example.movie.dto.response.MovieResponseDto;
import org.example.movie.entity.Movie;
import org.example.movie.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public List<MovieResponseDto> getAllMovies() {
        return movieRepository.findAll()
                .stream().map(this::toMovieResponseDto).collect(Collectors.toList());
    }

    public MovieResponseDto getMovieById(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow();
        return toMovieResponseDto(movie);
    }

    public MovieResponseDto createMovie(MovieRequestDto request) {
        Movie movie = new Movie();
        movie.setName(request.getName());
        movie.setDescription(request.getDescription());
        movie.setLength(request.getLength());
        movie.setReleaseDate(movie.getReleaseDate());
        movie.setGenres(movie.getGenres());
        return toMovieResponseDto(movieRepository.save(movie));
    }

    public MovieResponseDto updateMovie(Long movieId, MovieRequestDto request) {

        Movie movie = movieRepository.findById(movieId).orElseThrow();
        movie.setName(request.getName());
        movie.setDescription(request.getDescription());
        movie.setLength(request.getLength());
        movie.setReleaseDate(movie.getReleaseDate());
        movie.setGenres(movie.getGenres());
        return toMovieResponseDto(movieRepository.save(movie));
    }

    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    private MovieResponseDto toMovieResponseDto(Movie movie) {
        MovieResponseDto response = new MovieResponseDto();
        response.setId(movie.getId());
        response.setName(movie.getName());
        response.setDescription(movie.getDescription());
        response.setLength(movie.getLength());
        response.setReleaseDate(movie.getReleaseDate());
        return response;
    }

}
