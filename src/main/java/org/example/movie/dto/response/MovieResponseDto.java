package org.example.movie.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class MovieResponseDto {

    private Long id;
    private String name;
    private String description;
    private Integer length;
    private LocalDate releaseDate;
    private List<String> genres;
}
