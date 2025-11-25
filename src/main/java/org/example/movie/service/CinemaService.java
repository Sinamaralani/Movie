package org.example.movie.service;

import lombok.RequiredArgsConstructor;
import org.example.movie.repository.CinemaRepository;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CinemaService {

    private final CinemaRepository cinemaRepository;
}
