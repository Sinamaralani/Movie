package org.example.movie.service;

import lombok.RequiredArgsConstructor;
import org.example.movie.repository.ReservationRepository;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
}
