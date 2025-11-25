package org.example.movie.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.moviereservation.enums.SeatStatus;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double price;
    private Integer number;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;
}
